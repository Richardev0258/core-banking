package co.credibanco.corebanking.dto.card;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EnrollCardRequest {
    @NotBlank
    private String identifier;

    @NotNull
    private Integer validationNumber;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    public Integer getValidationNumber() { return validationNumber; }
    public void setValidationNumber(Integer validationNumber) { this.validationNumber = validationNumber; }
}
