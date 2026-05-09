package com.bet.betapi.adapters.web;

import com.bet.betapi.domain.StatusPagamento;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TestApiControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private ObjectNode validPayload() {
        ObjectNode payload = objectMapper.createObjectNode();
        payload.put("id", UUID.randomUUID().toString());
        payload.put("data", LocalDate.now().toString());
        payload.put("statusPagamento", StatusPagamento.INCLUIDO.name());
        payload.put("valor", new BigDecimal("250.00").toPlainString());
        payload.put("idPagador", UUID.randomUUID().toString());
        payload.put("idRecebedor", UUID.randomUUID().toString());
        return payload;
    }

    @Test
    void payloadValido_retorna201() throws Exception {
        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validPayload())))
                .andExpect(status().isCreated())
                .andExpect(content().string("Pagamento recebido com sucesso."));
    }

    @Test
    void payloadSemId_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("id");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void payloadSemData_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("data");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void payloadSemValor_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("valor");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void payloadSemStatusPagamento_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("statusPagamento");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void payloadSemIdPagador_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("idPagador");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void payloadSemIdRecebedor_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.remove("idRecebedor");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void statusPagamentoInvalido_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.put("statusPagamento", "INVALIDO");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void formatoDataInvalido_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.put("data", "01/01/2025");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void uuidIdInvalido_retorna400() throws Exception {
        ObjectNode payload = validPayload();
        payload.put("id", "nao-e-um-uuid");

        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void todosOsStatusPagamentoValidos_retornam201() throws Exception {
        for (StatusPagamento status : StatusPagamento.values()) {
            ObjectNode payload = validPayload();
            payload.put("statusPagamento", status.name());

            mockMvc.perform(post("/teste-api")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(payload)))
                    .andExpect(status().isCreated());
        }
    }

    @Test
    void bodyVazio_retorna400() throws Exception {
        mockMvc.perform(post("/teste-api")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}
