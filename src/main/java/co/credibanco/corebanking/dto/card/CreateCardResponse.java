package co.credibanco.corebanking.dto.card;

public class CreateCardResponse {
    private String code;
    private String message;
    private int validationNumber;
    private String maskedPan;
    private String identifier;

    public CreateCardResponse() {}

    public CreateCardResponse(String code, String message, int validationNumber, String maskedPan, String identifier) {
        this.code = code;
        this.message = message;
        this.validationNumber = validationNumber;
        this.maskedPan = maskedPan;
        this.identifier = identifier;
    }

    // getters / setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public int getValidationNumber() { return validationNumber; }
    public void setValidationNumber(int validationNumber) { this.validationNumber = validationNumber; }
    public String getMaskedPan() { return maskedPan; }
    public void setMaskedPan(String maskedPan) { this.maskedPan = maskedPan; }
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
}
