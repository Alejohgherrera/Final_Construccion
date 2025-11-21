package app.infinite_castle.service;
import app.infinite_castle.model.MensajeTactico;
import app.infinite_castle.model.Pilar;
import app.infinite_castle.dto.MensajeRequest;
import app.infinite_castle.dto.ReconstruirMensajeRequest;
import app.infinite_castle.repository.MensajeTacticoRepository;
import app.infinite_castle.repository.PilarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MensajeTacticoService {
    
    @Autowired
    private MensajeTacticoRepository mensajeTacticoRepository;
    
    @Autowired
    private PilarRepository pilarRepository;
    
    public MensajeTactico crearMensaje(MensajeRequest request) {
        Pilar pilar = pilarRepository.findById(request.getPilarId())
            .orElseThrow(() -> new RuntimeException("Pilar no encontrado con ID: " + request.getPilarId()));
        
        MensajeTactico mensaje = new MensajeTactico();
        mensaje.setPilar(pilar);
        mensaje.setContenidoFragmentado(request.getContenidoFragmentado());
        
        return mensajeTacticoRepository.save(mensaje);
    }
    
    public MensajeTactico reconstruirMensaje(Long id, ReconstruirMensajeRequest request) {
        MensajeTactico mensaje = mensajeTacticoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Mensaje no encontrado con ID: " + id));
        
        mensaje.setContenidoReconstruido(request.getContenidoReconstruido());
        return mensajeTacticoRepository.save(mensaje);
    }
    
    public MensajeTactico findById(Long id) {
        return mensajeTacticoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Mensaje no encontrado con ID: " + id));
    }
}