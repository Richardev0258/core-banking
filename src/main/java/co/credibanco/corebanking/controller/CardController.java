package co.credibanco.corebanking.controller;

import co.credibanco.corebanking.dto.card.*;
import co.credibanco.corebanking.service.CardService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;
    public CardController(CardService cardService) { this.cardService = cardService; }

    @PostMapping
    public ResponseEntity<CreateCardResponse> create(@Valid @RequestBody CreateCardRequest request) {
        CreateCardResponse resp = cardService.createCard(request);
        return ResponseEntity.status("00".equals(resp.getCode()) ? 201 : 400).body(resp);
    }

    @PostMapping("/enroll")
    public ResponseEntity<EnrollCardResponse> enroll(@Valid @RequestBody EnrollCardRequest request) {
        EnrollCardResponse resp = cardService.enrollCard(request);
        if ("00".equals(resp.getCode())) return ResponseEntity.ok(resp);
        if ("02".equals(resp.getCode())) return ResponseEntity.status(400).body(resp);
        return ResponseEntity.status(404).body(resp);
    }

    @GetMapping
    public ResponseEntity<CardResponse> getCard(@RequestParam("identifier") String identifier) {
        CardResponse resp = cardService.getCardByIdentifier(identifier);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping
    public ResponseEntity<CreateCardResponse> deleteCard(@Valid @RequestBody DeleteCardRequest request) {
        CreateCardResponse resp = cardService.deleteCard(request);
        return ResponseEntity.ok(resp);
    }
}
