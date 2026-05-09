
package com.bet.betapi.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pagamento {

    private UUID id;
    private LocalDate data;
    private StatusPagamento statusPagamento;
    private BigDecimal valor;
    private UUID idPagador;
    private UUID idRecebedor;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
