package com.bet.betapi.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoTeste {
    private UUID id;
    private LocalDate data;
    private StatusPagamento statusPagamento;
    private BigDecimal valor;
    private UUID idPagador;
    private UUID idRecebedor;
}
