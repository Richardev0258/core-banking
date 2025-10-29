package co.credibanco.corebanking.dto.card;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class CreateCardRequest implements Serializable {

    @NotBlank
    @Pattern(regexp = "\\d{16,19}", message = "PAN must be 16 to 19 digits")
    private String pan;

    @NotBlank
    @Size(min = 2, max = 100)
    private String titular;

    @NotBlank
    @Size(min = 10, max = 15)
    private String cedula;

    @NotBlank
    @Pattern(regexp = "Credito|Debito|Crédito|Débito", message = "tipo must be 'Credito' or 'Debito'")
    private String tipo;

    @NotBlank
    @Pattern(regexp = "\\d{10}", message = "telefono must be 10 digits")
    private String telefono;

    // getters / setters
    public String getPan() { return pan; }
    public void setPan(String pan) { this.pan = pan; }
    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
