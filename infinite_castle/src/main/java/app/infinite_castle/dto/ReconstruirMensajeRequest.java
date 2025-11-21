package app.infinite_castle.dto;

public class ReconstruirMensajeRequest {
    private String contenidoReconstruido;
    
    // Constructores
    public ReconstruirMensajeRequest() {}
    
    public ReconstruirMensajeRequest(String contenidoReconstruido) {
        this.contenidoReconstruido = contenidoReconstruido;
    }
    
    // Getters y Setters
    public String getContenidoReconstruido() {
        return contenidoReconstruido;
    }
    
    public void setContenidoReconstruido(String contenidoReconstruido) {
        this.contenidoReconstruido = contenidoReconstruido;
    }
}