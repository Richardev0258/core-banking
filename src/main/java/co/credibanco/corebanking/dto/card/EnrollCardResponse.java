package co.credibanco.corebanking.dto.card;

public class EnrollCardResponse {
    private String code;
    private String message;
    private String maskedPan;

    public EnrollCardResponse() {}

    public EnrollCardResponse(String code, String message, String maskedPan) {
        this.code = code;
        this.message = message;
        this.maskedPan = maskedPan;
    }

    // getters/setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getMaskedPan() { return maskedPan; }
    public void setMaskedPan(String maskedPan) { this.maskedPan = maskedPan; }
}
