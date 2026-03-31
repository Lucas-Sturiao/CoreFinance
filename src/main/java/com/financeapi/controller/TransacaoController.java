package com.financeapi.controller;

import com.financeapi.dto.RelatorioDTO;
import com.financeapi.dto.TransacaoDTO;
import com.financeapi.model.Transacao;
import com.financeapi.service.TransacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
@RequiredArgsConstructor
public class TransacaoController {

    private final TransacaoService service;

    // O @AuthenticationPrincipal extrai o userId (UUID do Supabase) do token JWT

    @GetMapping
    public ResponseEntity<List<Transacao>> listarTodas(@AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.listarTodas(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transacao> buscarPorId(@PathVariable Long id,
                                                 @AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.buscarPorId(id, userId));
    }

    @PostMapping
    public ResponseEntity<Transacao> criar(@Valid @RequestBody TransacaoDTO dto,
                                           @AuthenticationPrincipal String userId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transacao> atualizar(@PathVariable Long id,
                                               @Valid @RequestBody TransacaoDTO dto,
                                               @AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.atualizar(id, dto, userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id,
                                        @AuthenticationPrincipal String userId) {
        service.deletar(id, userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Transacao>> listarPorTipo(@PathVariable Transacao.Tipo tipo,
                                                         @AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.listarPorTipo(userId, tipo));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Transacao>> listarPorCategoria(@PathVariable Transacao.Categoria categoria,
                                                              @AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.listarPorCategoria(userId, categoria));
    }

    @GetMapping("/relatorio")
    public ResponseEntity<RelatorioDTO> relatorio(@RequestParam int mes,
                                                  @RequestParam int ano,
                                                  @AuthenticationPrincipal String userId) {
        return ResponseEntity.ok(service.gerarRelatorio(userId, mes, ano));
    }
}