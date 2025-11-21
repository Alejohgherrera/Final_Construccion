package app.infinite_castle.controller;

import app.infinite_castle.dto.MensajeRequest;
import app.infinite_castle.dto.ReconstruirMensajeRequest;
import app.infinite_castle.model.MensajeTactico;
import app.infinite_castle.service.MensajeTacticoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeTacticoController {
    
    @Autowired
    private MensajeTacticoService mensajeTacticoService;
    
    // POST /api/mensajes
    @PostMapping
    public ResponseEntity<MensajeTactico> crearMensaje(@RequestBody MensajeRequest request) {
        MensajeTactico mensaje = mensajeTacticoService.crearMensaje(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensaje);
    }
    
    // PUT /api/mensajes/{id}/reconstruir
    @PutMapping("/{id}/reconstruir")
    public ResponseEntity<MensajeTactico> reconstruirMensaje(
            @PathVariable Long id, 
            @RequestBody ReconstruirMensajeRequest request) {
        
        MensajeTactico mensaje = mensajeTacticoService.reconstruirMensaje(id, request);
        return ResponseEntity.ok(mensaje);
    }
}