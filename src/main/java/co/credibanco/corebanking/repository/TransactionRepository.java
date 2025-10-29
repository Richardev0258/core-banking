package co.credibanco.corebanking.repository;

import co.credibanco.corebanking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByReferenceNumberAndCard_Identifier(String referenceNumber, String identifier);
}
