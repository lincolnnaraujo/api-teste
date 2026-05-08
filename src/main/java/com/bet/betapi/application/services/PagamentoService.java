package com.bet.betapi.application.services;

import com.bet.betapi.domain.PagamentoTeste;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PagamentoService {

    private static final Logger logger = LoggerFactory.getLogger(PagamentoService.class);

    public void processarPagamento(PagamentoTeste pagamento) {
        logger.info("Recebido pagamento: {}", pagamento);
        // Futuramente, aqui entraria a lógica de negócio para processar o pagamento.
    }
}
