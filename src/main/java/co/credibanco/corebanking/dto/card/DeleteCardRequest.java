package co.credibanco.corebanking.dto.card;

import jakarta.validation.constraints.NotBlank;

public class DeleteCardRequest {
    @NotBlank
    private String identifier;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
}
