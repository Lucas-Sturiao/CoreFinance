package com.financeapi.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RelatorioDTO {
    private int mes;
    private int ano;
    private BigDecimal totalReceitas;
    private BigDecimal totalDespesas;
    private BigDecimal saldo;
    private Map<String, BigDecimal> gastosPorCategoria;
    private long qtdReceitas;
    private long qtdDespesas;
    private String maiorDespesaDescricao;
    private BigDecimal maiorDespesaValor;
}