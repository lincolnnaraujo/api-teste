package com.bet.betapi.adapters.persistence;

import com.bet.betapi.domain.Pagamento;
import com.bet.betapi.domain.ports.PagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PagamentoRepositoryAdapter implements PagamentoRepository {

    private final PagamentoJpaRepository jpaRepository;
    private final PagamentoMapper mapper;

    @Override
    public Pagamento save(Pagamento pagamento) {
        PagamentoEntity entity = mapper.toEntity(pagamento);
        return mapper.toDomain(jpaRepository.saveAndFlush(entity));
    }

    @Override
    public Optional<Pagamento> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Pagamento> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Pagamento update(Pagamento pagamento) {
        PagamentoEntity entity = mapper.toEntity(pagamento);
        return mapper.toDomain(jpaRepository.save(entity));
    }
}
