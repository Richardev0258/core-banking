package co.credibanco.corebanking.service.impl;

import co.credibanco.corebanking.dto.transaction.*;
import co.credibanco.corebanking.entity.Card;
import co.credibanco.corebanking.entity.Transaction;
import co.credibanco.corebanking.repository.CardRepository;
import co.credibanco.corebanking.repository.TransactionRepository;
import co.credibanco.corebanking.exception.NotFoundException;
import co.credibanco.corebanking.service.AuditService;
import co.credibanco.corebanking.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final CardRepository cardRepository;
    private final TransactionRepository txnRepo;
    private final AuditService auditService;

    public TransactionServiceImpl(CardRepository cardRepository, TransactionRepository txnRepo, AuditService auditService) {
        this.cardRepository = cardRepository;
        this.txnRepo = txnRepo;
        this.auditService = auditService;
    }

    @Override
    @Transactional
    public CreateTransactionResponse createTransaction(CreateTransactionRequest request) {
        Card card = cardRepository.findByIdentifier(request.getIdentifier())
                .orElse(null);

        if (card == null) {
            return new CreateTransactionResponse("01", "Tarjeta no existe", "Rechazada", request.getReferenceNumber());
        }

        if (!"ENROLADA".equalsIgnoreCase(card.getEstado())) {
            return new CreateTransactionResponse("02", "Tarjeta no enrolada", "Rechazada", request.getReferenceNumber());
        }

        Transaction t = new Transaction();
        t.setCard(card);
        t.setReferenceNumber(request.getReferenceNumber());
        t.setTotal(request.getTotal());
        t.setAddress(request.getAddress());
        t.setStatus("Aprobada");
        t.setCreatedAt(LocalDateTime.now());
        txnRepo.save(t);

        auditService.record("Transaction", request.getReferenceNumber(), "CREATE", "total=" + request.getTotal(), "system");

        return new CreateTransactionResponse("00", "Compra exitosa", "Aprobada", request.getReferenceNumber());
    }

    @Override
    @Transactional
    public CreateTransactionResponse annullTransaction(AnnullTransactionRequest request) {
        // get transaction by reference and identifier
        Optional<Transaction> opt = txnRepo.findByReferenceNumberAndCard_Identifier(request.getReferenceNumber(), request.getIdentifier());
        if (opt.isEmpty()) {
            return new CreateTransactionResponse("01", "numero de referencia inválido", "No aplicable", request.getReferenceNumber());
        }

        Transaction txn = opt.get();
        // check time window < 5 minutes
        Duration diff = Duration.between(txn.getCreatedAt(), LocalDateTime.now());
        if (diff.toMinutes() >= 5) {
            return new CreateTransactionResponse("02", "No se puede anular transacción", txn.getStatus(), request.getReferenceNumber());
        }

        txn.setStatus("Anulada");
        txn.setAnnulledAt(LocalDateTime.now());
        txnRepo.save(txn);

        auditService.record("Transaction", request.getReferenceNumber(), "ANNUL", "annulled", "system");

        return new CreateTransactionResponse("00", "Compra anulada", "Anulada", request.getReferenceNumber());
    }
}
