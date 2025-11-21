package app.infinite_castle.controller;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.infinite_castle.dto.ActualizarPosicionRequest;
import app.infinite_castle.model.Pilar;
import app.infinite_castle.service.PilarService;

@RestController
@RequestMapping("/api/pilares")
public class PilarController {
    
    @Autowired
    private PilarService pilarService;
    
    // GET /api/pilares/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pilar> getPilar(@PathVariable Long id) {
        Pilar pilar = pilarService.findById(id);
        return ResponseEntity.ok(pilar);
    }
    
    // POST /api/pilares/actualizar-posicion
    @PostMapping("/actualizar-posicion")
    public ResponseEntity<Map<String, Object>> actualizarPosicion(
            @RequestBody ActualizarPosicionRequest request) {
        
        Pilar pilarActualizado = pilarService.actualizarPosicion(request);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Posición actualizada exitosamente.");
        response.put("pilar", pilarActualizado);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}