package co.credibanco.corebanking.dto.card;

public class CardResponse {
    private String maskedPan;
    private String titular;
    private String cedula;
    private String telefono;
    private String estado;

    public CardResponse() {}

    public CardResponse(String maskedPan, String titular, String cedula, String telefono, String estado) {
        this.maskedPan = maskedPan;
        this.titular = titular;
        this.cedula = cedula;
        this.telefono = telefono;
        this.estado = estado;
    }

    // getters/setters
    public String getMaskedPan() { return maskedPan; }
    public void setMaskedPan(String maskedPan) { this.maskedPan = maskedPan; }
    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
