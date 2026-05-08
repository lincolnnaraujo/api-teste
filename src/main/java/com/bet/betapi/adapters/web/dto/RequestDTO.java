package com.bet.betapi.adapters.web.dto;

import com.bet.betapi.domain.StatusPagamento;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class RequestDTO {
    @NotNull
    private UUID id;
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
