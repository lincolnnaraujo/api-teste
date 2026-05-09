package com.bet.betapi;

import com.bet.betapi.adapters.web.dto.PagamentoRequestDTO;
import com.bet.betapi.adapters.web.dto.PagamentoResponseDTO;
import com.bet.betapi.domain.StatusPagamento;
import com.bet.betapi.adapters.persistence.PagamentoJpaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class PaymentPersistenceIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private PagamentoJpaRepository pagamentoRepository;

    @AfterEach
    public void tearDown() {
        pagamentoRepository.deleteAll();
    }

    @Test
    void shouldPerformFullCrudLifecycle() {
        // 1. Create
        PagamentoRequestDTO newPayment = PagamentoRequestDTO.builder()
                .data(LocalDate.now())
                .statusPagamento(StatusPagamento.INCLUIDO)
                .valor(new BigDecimal("123.45"))
                .idPagador(UUID.randomUUID())
                .idRecebedor(UUID.randomUUID())
                .build();

        ResponseEntity<PagamentoResponseDTO> createResponse = restTemplate.postForEntity("/pagamentos", newPayment, PagamentoResponseDTO.class);

        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        PagamentoResponseDTO createdPayment = createResponse.getBody();
        assertThat(createdPayment).isNotNull();
        assertThat(createdPayment.getId()).isNotNull();
        assertThat(createdPayment.getValor()).isEqualByComparingTo("123.45");
        assertThat(createdPayment.getStatusPagamento()).isEqualTo(StatusPagamento.INCLUIDO);

        UUID paymentId = createdPayment.getId();

        // 2. Read
        ResponseEntity<PagamentoResponseDTO> retrievedResponse = restTemplate.getForEntity("/pagamentos/" + paymentId, PagamentoResponseDTO.class);
        assertThat(retrievedResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        PagamentoResponseDTO retrievedPayment = retrievedResponse.getBody();
        assertThat(retrievedPayment).isNotNull();
        assertThat(retrievedPayment.getId()).isEqualTo(paymentId);
        assertThat(retrievedPayment.getValor()).isEqualByComparingTo("123.45");

        // 3. Update
        PagamentoRequestDTO updatedPaymentRequest = PagamentoRequestDTO.builder()
                .data(LocalDate.now().plusDays(1))
                .statusPagamento(StatusPagamento.AUTORIZADO)
                .valor(new BigDecimal("543.21"))
                .idPagador(newPayment.getIdPagador())
                .idRecebedor(newPayment.getIdRecebedor())
                .build();

        restTemplate.put("/pagamentos/" + paymentId, updatedPaymentRequest);
        
        ResponseEntity<PagamentoResponseDTO> updatedResponse = restTemplate.getForEntity("/pagamentos/" + paymentId, PagamentoResponseDTO.class);
        assertThat(updatedResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        PagamentoResponseDTO updatedPayment = updatedResponse.getBody();
        assertThat(updatedPayment).isNotNull();
        assertThat(updatedPayment.getStatusPagamento()).isEqualTo(StatusPagamento.AUTORIZADO);
        assertThat(updatedPayment.getValor()).isEqualByComparingTo("543.21");

        // 4. Delete
        restTemplate.delete("/pagamentos/" + paymentId);

        ResponseEntity<PagamentoResponseDTO> deletedResponse = restTemplate.getForEntity("/pagamentos/" + paymentId, PagamentoResponseDTO.class);
        assertThat(deletedResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
