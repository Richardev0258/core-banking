package co.credibanco.corebanking.repository;

import co.credibanco.corebanking.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {
    Optional<Card> findByIdentifier(String identifier);
    boolean existsByIdentifier(String identifier);
}
