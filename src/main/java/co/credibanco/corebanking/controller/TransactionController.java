package co.credibanco.corebanking.controller;

import co.credibanco.corebanking.dto.transaction.*;
import co.credibanco.corebanking.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService txnService;

    public TransactionController(TransactionService txnService) { this.txnService = txnService; }

    @PostMapping
    public ResponseEntity<CreateTransactionResponse> create(@Valid @RequestBody CreateTransactionRequest request) {
        CreateTransactionResponse resp = txnService.createTransaction(request);
        if ("00".equals(resp.getCode())) return ResponseEntity.status(201).body(resp);
        if ("01".equals(resp.getCode())) return ResponseEntity.status(404).body(resp);
        return ResponseEntity.status(400).body(resp);
    }

    @PostMapping("/annull")
    public ResponseEntity<CreateTransactionResponse> annull(@Valid @RequestBody AnnullTransactionRequest request) {
        CreateTransactionResponse resp = txnService.annullTransaction(request);
        if ("00".equals(resp.getCode())) return ResponseEntity.ok(resp);
        if ("01".equals(resp.getCode())) return ResponseEntity.status(404).body(resp);
        return ResponseEntity.status(400).body(resp);
    }

}