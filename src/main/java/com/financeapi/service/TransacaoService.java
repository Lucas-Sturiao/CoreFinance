package com.financeapi.service;

import com.financeapi.dto.RelatorioDTO;
import com.financeapi.dto.TransacaoDTO;
import com.financeapi.model.Transacao;
import com.financeapi.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final TransacaoRepository repository;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    public List<Transacao> listarTodas(String userId) {
        return repository.findByUserId(userId);
    }

    public Transacao buscarPorId(Long id, String userId) {
        Transacao t = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Transação não encontrada com ID: " + id));

        if (!t.getUserId().equals(userId)) {
            throw new AccessDeniedException("Acesso negado a esta transação");
        }

        return t;
    }

    public Transacao criar(TransacaoDTO dto, String userId) {
        Transacao transacao = Transacao.builder()
                .userId(userId)
                .descricao(dto.getDescricao())
                .valor(dto.getValor())
                .categoria(dto.getCategoria())
                .tipo(dto.getTipo())
                .data(dto.getData())
                .observacao(dto.getObservacao())
                .build();
        return repository.save(transacao);
    }

    public Transacao atualizar(Long id, TransacaoDTO dto, String userId) {
        Transacao existente = buscarPorId(id, userId);
        existente.setDescricao(dto.getDescricao());
        existente.setValor(dto.getValor());
        existente.setCategoria(dto.getCategoria());
        existente.setTipo(dto.getTipo());
        existente.setData(dto.getData());
        existente.setObservacao(dto.getObservacao());
        return repository.save(existente);
    }

    public void deletar(Long id, String userId) {
        buscarPorId(id, userId); // valida posse
        repository.deleteById(id);
    }

    // ── FILTROS ───────────────────────────────────────────────────────────────

    public List<Transacao> listarPorTipo(String userId, Transacao.Tipo tipo) {
        return repository.findByUserIdAndTipo(userId, tipo);
    }

    public List<Transacao> listarPorCategoria(String userId, Transacao.Categoria categoria) {
        return repository.findByUserIdAndCategoria(userId, categoria);
    }

    // ── RELATÓRIO ─────────────────────────────────────────────────────────────

    public RelatorioDTO gerarRelatorio(String userId, int mes, int ano) {
        List<Transacao> transacoes = repository.findByUserIdAndMesAndAno(userId, mes, ano);

        List<Transacao> receitas = transacoes.stream()
                .filter(t -> t.getTipo() == Transacao.Tipo.RECEITA).toList();
        List<Transacao> despesas = transacoes.stream()
                .filter(t -> t.getTipo() == Transacao.Tipo.DESPESA).toList();

        BigDecimal totalReceitas = receitas.stream()
                .map(Transacao::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalDespesas = despesas.stream()
                .map(Transacao::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> gastosPorCategoria = despesas.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getCategoria().name(),
                        Collectors.reducing(BigDecimal.ZERO, Transacao::getValor, BigDecimal::add)
                ));

        Transacao maiorDespesa = despesas.stream()
                .max(Comparator.comparing(Transacao::getValor)).orElse(null);

        return RelatorioDTO.builder()
                .mes(mes).ano(ano)
                .totalReceitas(totalReceitas)
                .totalDespesas(totalDespesas)
                .saldo(totalReceitas.subtract(totalDespesas))
                .gastosPorCategoria(gastosPorCategoria)
                .qtdReceitas(receitas.size())
                .qtdDespesas(despesas.size())
                .maiorDespesaDescricao(maiorDespesa != null ? maiorDespesa.getDescricao() : null)
                .maiorDespesaValor(maiorDespesa != null ? maiorDespesa.getValor() : null)
                .build();
    }
}