package com.financeapi.dto;

import com.financeapi.model.Transacao;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransacaoDTO {

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero")
    private BigDecimal valor;

    @NotNull(message = "Categoria é obrigatória")
    private Transacao.Categoria categoria;

    @NotNull(message = "Tipo é obrigatório")
    private Transacao.Tipo tipo;

    @NotNull(message = "Data é obrigatória")
    private LocalDate data;

    private String observacao;
}