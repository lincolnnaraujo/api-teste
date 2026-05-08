package com.bet.betapi.adapters.web;

import com.bet.betapi.adapters.web.dto.RequestDTO;
import com.bet.betapi.application.services.PagamentoService;
import com.bet.betapi.domain.PagamentoTeste;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class TestApiController {

    private final PagamentoService pagamentoService;

    public TestApiController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping("/teste-api")
    public ResponseEntity<String> postTest(@Valid @RequestBody RequestDTO request) {
        PagamentoTeste pagamento = new PagamentoTeste(
                request.getId(),
                request.getData(),
                request.getStatusPagamento(),
                request.getValor(),
                request.getIdPagador(),
                request.getIdRecebedor()
        );
        pagamentoService.processarPagamento(pagamento);
        return ResponseEntity.status(HttpStatus.CREATED).body("Pagamento recebido com sucesso.");
    }
}
