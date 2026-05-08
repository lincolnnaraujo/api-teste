package com.bet.betapi.adapters.web;

import com.bet.betapi.application.services.PagamentoService;
import com.bet.betapi.domain.StatusPagamento;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(TestApiController.class)
public class TestApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PagamentoService pagamentoService;

    private ObjectNode createValidPayload() {
        ObjectNode payload = objectMapper.createObjectNode();
        payload.put("id", UUID.randomUUID().toString());
        payload.put("data", LocalDate.now().toString());
        payload.put("statusPagamento", StatusPagamento.INCLUIDO.toString());
        payload.put("valor", new BigDecimal("100.00"));
        payload.put("idPagador", UUID.randomUUID().toString());
        payload.put("idRecebedor", UUID.randomUUID().toString());
        return payload;
    }

    @Test
    void postTest_withValidPayload_shouldReturnCreated() throws Exception {
        ObjectNode payload = createValidPayload();

        mockMvc.perform(post("/teste-api")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andExpect(content().string("Pagamento recebido com sucesso."));
    }

    @Test
    void postTest_withMissingField_shouldReturnBadRequest() throws Exception {
        ObjectNode payload = createValidPayload();
        payload.remove("id"); // Remove a required field

        mockMvc.perform(post("/teste-api")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postTest_withInvalidDateFormat_shouldReturnBadRequest() throws Exception {
        ObjectNode payload = createValidPayload();
        payload.put("data", "2023/01/01"); // Invalid format

        mockMvc.perform(post("/teste-api")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postTest_withInvalidEnumValue_shouldReturnBadRequest() throws Exception {
        ObjectNode payload = createValidPayload();
        payload.put("statusPagamento", "INVALID_STATUS"); // Invalid enum

        mockMvc.perform(post("/teste-api")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }
}
