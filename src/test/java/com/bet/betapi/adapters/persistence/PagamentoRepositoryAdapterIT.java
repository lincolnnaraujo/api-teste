package com.bet.betapi.adapters.persistence;

import com.bet.betapi.domain.Pagamento;
import com.bet.betapi.domain.StatusPagamento;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@Import({PagamentoRepositoryAdapter.class, PagamentoMapper.class})
class PagamentoRepositoryAdapterIT {

    @Autowired
    private PagamentoRepositoryAdapter adapter;

    private Pagamento buildPagamento() {
        return Pagamento.builder()
                .data(LocalDate.now())
                .statusPagamento(StatusPagamento.INCLUIDO)
                .valor(new BigDecimal("150.00"))
                .idPagador(UUID.randomUUID())
                .idRecebedor(UUID.randomUUID())
                .build();
    }

    @Test
    void save_devePersistirERetornarComId() {
        Pagamento saved = adapter.save(buildPagamento());

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getValor()).isEqualByComparingTo("150.00");
    }

    @Test
    void findById_deveRetornarPagamentoExistente() {
        Pagamento saved = adapter.save(buildPagamento());

        Optional<Pagamento> found = adapter.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(saved.getId());
        assertThat(found.get().getStatusPagamento()).isEqualTo(StatusPagamento.INCLUIDO);
    }

    @Test
    void findById_deveRetornarVazioParaIdInexistente() {
        Optional<Pagamento> found = adapter.findById(UUID.randomUUID());

        assertThat(found).isEmpty();
    }

    @Test
    void findAll_deveRetornarTodosOsPagamentos() {
        adapter.save(buildPagamento());
        adapter.save(buildPagamento());

        List<Pagamento> all = adapter.findAll();

        assertThat(all).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void update_deveAtualizarStatusDoPagamento() {
        Pagamento saved = adapter.save(buildPagamento());
        saved.setStatusPagamento(StatusPagamento.AUTORIZADO);

        Pagamento updated = adapter.save(saved);

        assertThat(updated.getStatusPagamento()).isEqualTo(StatusPagamento.AUTORIZADO);
        assertThat(updated.getId()).isEqualTo(saved.getId());
    }

    @Test
    void save_devePopularTimestamps() {
        Pagamento saved = adapter.save(buildPagamento());

        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
    }

    @Test
    void deleteById_deveRemoverOPagamento() {
        Pagamento saved = adapter.save(buildPagamento());

        adapter.deleteById(saved.getId());

        Optional<Pagamento> found = adapter.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}
