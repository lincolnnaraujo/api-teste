
package com.bet.betapi.adapters.web;

import com.bet.betapi.adapters.web.dto.PagamentoMapper;
import com.bet.betapi.adapters.web.dto.PagamentoRequestDTO;
import com.bet.betapi.adapters.web.dto.PagamentoResponseDTO;
import com.bet.betapi.application.services.PagamentoService;
import com.bet.betapi.domain.Pagamento;
import com.bet.betapi.domain.StatusPagamento;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PagamentoController.class)
@Import(PagamentoMapper.class)
public class PagamentoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PagamentoService pagamentoService;

    @Autowired
    private PagamentoMapper pagamentoMapper;

    private PagamentoRequestDTO requestDTO;
    private Pagamento pagamento;
    private PagamentoResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new PagamentoRequestDTO();
        requestDTO.setData(LocalDate.now());
        requestDTO.setStatusPagamento(StatusPagamento.INCLUIDO);
        requestDTO.setValor(new BigDecimal("100.00"));
        requestDTO.setIdPagador(UUID.randomUUID());
        requestDTO.setIdRecebedor(UUID.randomUUID());

        pagamento = new Pagamento();
        pagamento.setId(UUID.randomUUID());
        pagamento.setData(requestDTO.getData());
        pagamento.setStatusPagamento(requestDTO.getStatusPagamento());
        pagamento.setValor(requestDTO.getValor());
        pagamento.setIdPagador(requestDTO.getIdPagador());
        pagamento.setIdRecebedor(requestDTO.getIdRecebedor());

        responseDTO = new PagamentoResponseDTO();
        responseDTO.setId(pagamento.getId());
        responseDTO.setData(pagamento.getData());
        responseDTO.setStatusPagamento(pagamento.getStatusPagamento());
        responseDTO.setValor(pagamento.getValor());
        responseDTO.setIdPagador(pagamento.getIdPagador());
        responseDTO.setIdRecebedor(pagamento.getIdRecebedor());
    }

    @Test
    void criarPagamento_withValidPayload_shouldReturnCreated() throws Exception {
        when(pagamentoService.criarPagamento(any(Pagamento.class))).thenReturn(pagamento);

        mockMvc.perform(post("/pagamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(pagamento.getId().toString()));
    }

    @Test
    void listarPagamentos_shouldReturnOk() throws Exception {
        when(pagamentoService.listarPagamentos()).thenReturn(Collections.singletonList(pagamento));

        mockMvc.perform(get("/pagamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(pagamento.getId().toString()));
    }

    @Test
    void buscarPagamentoPorId_withExistingId_shouldReturnOk() throws Exception {
        when(pagamentoService.buscarPagamentoPorId(pagamento.getId())).thenReturn(Optional.of(pagamento));

        mockMvc.perform(get("/pagamentos/{id}", pagamento.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(pagamento.getId().toString()));
    }

    @Test
    void buscarPagamentoPorId_withNonExistingId_shouldReturnNotFound() throws Exception {
        when(pagamentoService.buscarPagamentoPorId(any(UUID.class))).thenReturn(Optional.empty());

        mockMvc.perform(get("/pagamentos/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void atualizarPagamento_withExistingId_shouldReturnOk() throws Exception {
        when(pagamentoService.atualizarPagamento(any(UUID.class), any(Pagamento.class))).thenReturn(Optional.of(pagamento));

        mockMvc.perform(put("/pagamentos/{id}", pagamento.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(pagamento.getId().toString()));
    }

    @Test
    void deletarPagamento_withExistingId_shouldReturnNoContent() throws Exception {
        when(pagamentoService.deletarPagamento(pagamento.getId())).thenReturn(true);

        mockMvc.perform(delete("/pagamentos/{id}", pagamento.getId()))
                .andExpect(status().isNoContent());
    }
}
