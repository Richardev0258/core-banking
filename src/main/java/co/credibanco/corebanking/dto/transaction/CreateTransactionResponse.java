package co.credibanco.corebanking.dto.transaction;

public class CreateTransactionResponse {
    private String code;
    private String message;
    private String transactionState;
    private String referenceNumber;

    public CreateTransactionResponse() {}

    public CreateTransactionResponse(String code, String message, String transactionState, String referenceNumber) {
        this.code = code;
        this.message = message;
        this.transactionState = transactionState;
        this.referenceNumber = referenceNumber;
    }

    // getters/setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getTransactionState() { return transactionState; }
    public void setTransactionState(String transactionState) { this.transactionState = transactionState; }
    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
}