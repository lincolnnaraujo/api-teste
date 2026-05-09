package com.bet.betapi.adapters.web;

import com.bet.betapi.adapters.web.dto.PagamentoMapper;
import com.bet.betapi.adapters.web.dto.PagamentoRequestDTO;
import com.bet.betapi.adapters.web.dto.PagamentoResponseDTO;
import com.bet.betapi.application.services.PagamentoService;
import com.bet.betapi.domain.Pagamento;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;
    private final PagamentoMapper pagamentoMapper;

    public PagamentoController(PagamentoService pagamentoService, PagamentoMapper pagamentoMapper) {
        this.pagamentoService = pagamentoService;
        this.pagamentoMapper = pagamentoMapper;
    }

    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> criarPagamento(@Valid @RequestBody PagamentoRequestDTO request) {
        Pagamento pagamento = Pagamento.builder()
                .data(request.getData())
                .statusPagamento(request.getStatusPagamento())
                .valor(request.getValor())
                .idPagador(request.getIdPagador())
                .idRecebedor(request.getIdRecebedor())
                .build();
        Pagamento novoPagamento = pagamentoService.criarPagamento(pagamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoMapper.toResponseDTO(novoPagamento));
    }

    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarPagamentos() {
        List<PagamentoResponseDTO> pagamentos = pagamentoService.listarPagamentos().stream()
                .map(pagamentoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(pagamentos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> buscarPagamentoPorId(@PathVariable UUID id) {
        Optional<Pagamento> pagamento = pagamentoService.buscarPagamentoPorId(id);
        return pagamento.map(p -> ResponseEntity.ok(pagamentoMapper.toResponseDTO(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> atualizarPagamento(@PathVariable UUID id, @Valid @RequestBody PagamentoRequestDTO request) {
        Pagamento pagamentoAtualizado = Pagamento.builder()
                .data(request.getData())
                .statusPagamento(request.getStatusPagamento())
                .valor(request.getValor())
                .idPagador(request.getIdPagador())
                .idRecebedor(request.getIdRecebedor())
                .build();
        Optional<Pagamento> pagamento = pagamentoService.atualizarPagamento(id, pagamentoAtualizado);
        return pagamento.map(p -> ResponseEntity.ok(pagamentoMapper.toResponseDTO(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPagamento(@PathVariable UUID id) {
        if (pagamentoService.deletarPagamento(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
