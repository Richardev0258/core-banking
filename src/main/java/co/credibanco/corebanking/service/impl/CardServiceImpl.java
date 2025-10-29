package co.credibanco.corebanking.service.impl;

import co.credibanco.corebanking.dto.card.*;
import co.credibanco.corebanking.entity.Card;
import co.credibanco.corebanking.repository.CardRepository;
import co.credibanco.corebanking.service.AuditService;
import co.credibanco.corebanking.service.CardService;
import co.credibanco.corebanking.util.HashUtil;
import co.credibanco.corebanking.util.PanUtil;
import co.credibanco.corebanking.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Service
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final AuditService auditService;
    private final Random random = new Random();

    public CardServiceImpl(CardRepository cardRepository, AuditService auditService) {
        this.cardRepository = cardRepository;
        this.auditService = auditService;
    }

    @Override
    @Transactional
    public CreateCardResponse createCard(CreateCardRequest request) {
        // generate validation number
        int validation = random.nextInt(100) + 1; // 1-100

        // generate identifier: hash(pan + date)
        String date = LocalDate.now().toString().replace("-", "");
        String identifier = HashUtil.sha256(request.getPan() + date);

        Card c = new Card();
        c.setIdentifier(identifier);
        c.setPan(request.getPan());
        c.setTitular(request.getTitular());
        c.setCedula(request.getCedula());
        c.setTipo(request.getTipo());
        c.setTelefono(request.getTelefono());
        c.setValidationNumber(validation);
        c.setEstado("CREADA");
        c.setCreatedAt(LocalDateTime.now());
        cardRepository.save(c);

        // audit
        auditService.record("Card", identifier, "CREATE", "pan=" + PanUtil.mask(request.getPan()), "system");

        return new CreateCardResponse("00", "Éxito", validation, PanUtil.mask(request.getPan()), identifier);
    }

    @Override
    @Transactional
    public EnrollCardResponse enrollCard(EnrollCardRequest request) {
        Card card = cardRepository.findByIdentifier(request.getIdentifier())
                .orElseThrow(() -> new NotFoundException("Tarjeta no existe"));

        if (!card.getValidationNumber().equals(request.getValidationNumber())) {
            auditService.record("Card", card.getIdentifier(), "ENROLL_FAILED", "invalid validation", "system");
            return new EnrollCardResponse("02", "Número de validación inválido", PanUtil.mask(card.getPan()));
        }

        card.setEstado("ENROLADA");
        card.setUpdatedAt(LocalDateTime.now());
        cardRepository.save(card);

        auditService.record("Card", card.getIdentifier(), "ENROLL", "success", "system");
        return new EnrollCardResponse("00", "Éxito", PanUtil.mask(card.getPan()));
    }

    @Override
    @Transactional(readOnly = true)
    public CardResponse getCardByIdentifier(String identifier) {
        Card card = cardRepository.findByIdentifier(identifier)
                .orElseThrow(() -> new NotFoundException("Tarjeta no existe"));

        return new CardResponse(PanUtil.mask(card.getPan()), card.getTitular(), card.getCedula(), card.getTelefono(), card.getEstado());
    }

    @Override
    @Transactional
    public CreateCardResponse deleteCard(DeleteCardRequest request) {
        Card card = cardRepository.findByIdentifier(request.getIdentifier())
                .orElseThrow(() -> new NotFoundException("Tarjeta no existe"));

        if ("INACTIVA".equalsIgnoreCase(card.getEstado())) {
            return new CreateCardResponse("01", "No se ha eliminado la tarjeta", 0, PanUtil.mask(card.getPan()), card.getIdentifier());
        }

        card.setEstado("INACTIVA");
        card.setUpdatedAt(LocalDateTime.now());
        cardRepository.save(card);

        auditService.record("Card", card.getIdentifier(), "DELETE", "logical delete", "system");
        return new CreateCardResponse("00", "Se ha eliminado la tarjeta", 0, PanUtil.mask(card.getPan()), card.getIdentifier());
    }
}
