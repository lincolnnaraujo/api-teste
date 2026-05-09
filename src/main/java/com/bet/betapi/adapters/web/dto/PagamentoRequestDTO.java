package com.bet.betapi.adapters.web.dto;

import com.bet.betapi.domain.StatusPagamento;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoRequestDTO {
    @NotNull
    private LocalDate data;
    @NotNull
    private StatusPagamento statusPagamento;
    @NotNull
    private BigDecimal valor;
    @NotNull
    private UUID idPagador;
    @NotNull
    private UUID idRecebedor;
}
