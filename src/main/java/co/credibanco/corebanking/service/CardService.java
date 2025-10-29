package co.credibanco.corebanking.service;

import co.credibanco.corebanking.dto.card.*;
import java.util.Optional;

public interface CardService {
    CreateCardResponse createCard(CreateCardRequest request);
    EnrollCardResponse enrollCard(EnrollCardRequest request);
    CardResponse getCardByIdentifier(String identifier);
    CreateCardResponse deleteCard(DeleteCardRequest request);
}
