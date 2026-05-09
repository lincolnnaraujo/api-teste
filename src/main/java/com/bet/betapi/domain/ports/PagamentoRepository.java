package com.bet.betapi.domain.ports;

import com.bet.betapi.domain.Pagamento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PagamentoRepository {
    Pagamento save(Pagamento pagamento);
    Optional<Pagamento> findById(UUID id);
    List<Pagamento> findAll();
    void deleteById(UUID id);
    Pagamento update(Pagamento pagamento);
}
