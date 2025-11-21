package app.infinite_castle.service;

import app.infinite_castle.model.Pilar;
import app.infinite_castle.dto.TriangulacionResponse;
import app.infinite_castle.repository.PilarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InteligenciaService {
    
    @Autowired
    private PilarRepository pilarRepository;
    
    public TriangulacionResponse calcularTriangulacion() {
        List<Pilar> pilares = pilarRepository.findAll();
        
        // Algoritmo simple de triangulación - promedio de posiciones
        double avgX = pilares.stream().mapToInt(Pilar::getPosX).average().orElse(0);
        double avgY = pilares.stream().mapToInt(Pilar::getPosY).average().orElse(0);
        
        // Nivel de confianza basado en cuántos pilares reportan
        double confianza = Math.min(0.95, 0.3 + (pilares.size() * 0.2));
        
        TriangulacionResponse response = new TriangulacionResponse();
        TriangulacionResponse.Posicion posicion = new TriangulacionResponse.Posicion();
        posicion.setX((int) avgX);
        posicion.setY((int) avgY);
        
        response.setPosiblePosicionMuzan(posicion);
        response.setNivelConfianza(confianza);
        response.setDescripcion("Probabilidad " + (confianza > 0.7 ? "alta" : "media") + 
                              " de presencia demoníaca en las coordenadas dadas.");
        
        return response;
    }
}