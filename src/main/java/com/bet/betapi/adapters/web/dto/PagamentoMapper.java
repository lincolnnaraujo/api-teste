package com.bet.betapi.adapters.web.dto;

import com.bet.betapi.domain.Pagamento;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {

    public PagamentoResponseDTO toResponseDTO(Pagamento pagamento) {
        PagamentoResponseDTO dto = new PagamentoResponseDTO();
        dto.setId(pagamento.getId());
        dto.setData(pagamento.getData());
        dto.setStatusPagamento(pagamento.getStatusPagamento());
        dto.setValor(pagamento.getValor());
        dto.setIdPagador(pagamento.getIdPagador());
        dto.setIdRecebedor(pagamento.getIdRecebedor());
        dto.setCreatedAt(pagamento.getCreatedAt());
        dto.setUpdatedAt(pagamento.getUpdatedAt());
        return dto;
    }
}
