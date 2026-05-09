package com.bet.betapi.adapters.persistence;

import com.bet.betapi.domain.Pagamento;
import org.springframework.stereotype.Component;

@Component("persistencePagamentoMapper")
public class PagamentoMapper {

    public PagamentoEntity toEntity(Pagamento domain) {
        return PagamentoEntity.builder()
                .id(domain.getId())
                .data(domain.getData())
                .statusPagamento(domain.getStatusPagamento())
                .valor(domain.getValor())
                .idPagador(domain.getIdPagador())
                .idRecebedor(domain.getIdRecebedor())
                .build();
    }

    public Pagamento toDomain(PagamentoEntity entity) {
        return Pagamento.builder()
                .id(entity.getId())
                .data(entity.getData())
                .statusPagamento(entity.getStatusPagamento())
                .valor(entity.getValor())
                .idPagador(entity.getIdPagador())
                .idRecebedor(entity.getIdRecebedor())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
