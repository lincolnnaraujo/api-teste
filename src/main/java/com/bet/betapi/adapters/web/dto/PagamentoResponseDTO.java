package com.bet.betapi.adapters.web.dto;

import com.bet.betapi.domain.StatusPagamento;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PagamentoResponseDTO {
    private UUID id;
    private LocalDate data;
    private StatusPagamento statusPagamento;
    private BigDecimal valor;
    private UUID idPagador;
    private UUID idRecebedor;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
