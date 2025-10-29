package co.credibanco.corebanking.dto.transaction;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

public class CreateTransactionRequest {
    @NotBlank
    private String identifier;

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "referenceNumber must be 6 digits")
    private String referenceNumber;

    @NotNull
    @DecimalMin(value = "0.01", message = "total must be positive")
    private BigDecimal total;

    @NotBlank
    private String address;

    // getters/setters
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
