package com.financeapi.config;

import com.financeapi.model.Transacao;
import com.financeapi.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final TransacaoRepository repository;

    /**
     * Chame este método após o primeiro login do usuário no frontend.
     * Insere 3 transações de exemplo se o usuário ainda não tiver nenhuma.
     */
    public void seedParaNovoUsuario(String userId) {
        if (!repository.findByUserId(userId).isEmpty()) return;

        List<Transacao> exemplos = List.of(
                Transacao.builder()
                        .userId(userId)
                        .descricao("Salário março")
                        .valor(new BigDecimal("1800.00"))
                        .categoria(Transacao.Categoria.SALARIO)
                        .tipo(Transacao.Tipo.RECEITA)
                        .data(LocalDate.of(2026, 3, 5))
                        .observacao("Pagamento mensal")
                        .build(),
                Transacao.builder()
                        .userId(userId)
                        .descricao("Aluguel")
                        .valor(new BigDecimal("1000.00"))
                        .categoria(Transacao.Categoria.MORADIA)
                        .tipo(Transacao.Tipo.DESPESA)
                        .data(LocalDate.of(2026, 3, 10))
                        .observacao("Apartamento")
                        .build(),
                Transacao.builder()
                        .userId(userId)
                        .descricao("Alimentação")
                        .valor(new BigDecimal("600.00"))
                        .categoria(Transacao.Categoria.ALIMENTACAO)
                        .tipo(Transacao.Tipo.DESPESA)
                        .data(LocalDate.of(2026, 3, 15))
                        .observacao("Supermercado e refeições")
                        .build()
        );

        repository.saveAll(exemplos);
        log.info("Dados de exemplo inseridos para usuário: {}", userId);
    }
}