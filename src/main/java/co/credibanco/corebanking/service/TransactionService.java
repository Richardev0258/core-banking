package co.credibanco.corebanking.service;

import co.credibanco.corebanking.dto.transaction.*;
import co.credibanco.corebanking.entity.Transaction;

public interface TransactionService {
    CreateTransactionResponse createTransaction(CreateTransactionRequest request);
    CreateTransactionResponse annullTransaction(AnnullTransactionRequest request);
}
