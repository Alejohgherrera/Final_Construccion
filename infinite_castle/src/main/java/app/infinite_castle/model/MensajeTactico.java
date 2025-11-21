package app.infinite_castle.model;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "mensajes_tacticos")
public class MensajeTactico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "pilar_id", nullable = false)
    private Pilar pilar;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String contenidoFragmentado;
    
    @Column(columnDefinition = "TEXT")
    private String contenidoReconstruido;
    
    @CreationTimestamp
    private LocalDateTime timestamp;

    // Constructores
    public MensajeTactico() {}
    
    public MensajeTactico(Pilar pilar, String contenidoFragmentado) {
        this.pilar = pilar;
        this.contenidoFragmentado = contenidoFragmentado;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Pilar getPilar() {
        return pilar;
    }
    
    public void setPilar(Pilar pilar) {
        this.pilar = pilar;
    }
    
    public String getContenidoFragmentado() {
        return contenidoFragmentado;
    }
    
    public void setContenidoFragmentado(String contenidoFragmentado) {
        this.contenidoFragmentado = contenidoFragmentado;
    }
    
    public String getContenidoReconstruido() {
        return contenidoReconstruido;
    }
    
    public void setContenidoReconstruido(String contenidoReconstruido) {
        this.contenidoReconstruido = contenidoReconstruido;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}