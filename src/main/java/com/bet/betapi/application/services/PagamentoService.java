package com.bet.betapi.application.services;

import com.bet.betapi.domain.Pagamento;
import com.bet.betapi.domain.ports.PagamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    public Pagamento criarPagamento(Pagamento pagamento) {
        return pagamentoRepository.save(pagamento);
    }

    public List<Pagamento> listarPagamentos() {
        return pagamentoRepository.findAll();
    }

    public Optional<Pagamento> buscarPagamentoPorId(UUID id) {
        return pagamentoRepository.findById(id);
    }

    public Optional<Pagamento> atualizarPagamento(UUID id, Pagamento pagamentoAtualizado) {
        return pagamentoRepository.findById(id)
                .map(pagamento -> {
                    pagamento.setData(pagamentoAtualizado.getData());
                    pagamento.setStatusPagamento(pagamentoAtualizado.getStatusPagamento());
                    pagamento.setValor(pagamentoAtualizado.getValor());
                    pagamento.setIdPagador(pagamentoAtualizado.getIdPagador());
                    pagamento.setIdRecebedor(pagamentoAtualizado.getIdRecebedor());
                    return pagamentoRepository.save(pagamento);
                });
    }

    public boolean deletarPagamento(UUID id) {
        if (pagamentoRepository.findById(id).isPresent()) {
            pagamentoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
