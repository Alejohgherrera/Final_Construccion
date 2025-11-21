package app.infinite_castle.service;
import app.infinite_castle.model.Pilar;
import app.infinite_castle.dto.ActualizarPosicionRequest;
import app.infinite_castle.repository.PilarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PilarService {
    
    @Autowired
    private PilarRepository pilarRepository;
    
    public Pilar findById(Long id) {
        return pilarRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pilar no encontrado con ID: " + id));
    }
    
    public Pilar actualizarPosicion(ActualizarPosicionRequest request) {
        Pilar pilar = findById(request.getPilarId());
        pilar.setPosX(request.getPosX());
        pilar.setPosY(request.getPosY());
        pilar.setEstado(request.getEstado());
        return pilarRepository.save(pilar);
    }
}