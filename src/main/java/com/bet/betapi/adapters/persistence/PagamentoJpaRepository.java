package com.bet.betapi.adapters.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PagamentoJpaRepository extends JpaRepository<PagamentoEntity, UUID> {
}
