package app.infinite_castle.controller;
import app.infinite_castle.dto.TriangulacionResponse;
import app.infinite_castle.service.InteligenciaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inteligencia")
public class InteligenciaController {
    
    @Autowired
    private InteligenciaService inteligenciaService;
    
    // GET /api/inteligencia/triangulacion
    @GetMapping("/triangulacion")
    public ResponseEntity<TriangulacionResponse> getTriangulacion() {
        TriangulacionResponse triangulacion = inteligenciaService.calcularTriangulacion();
        return ResponseEntity.ok(triangulacion);
    }
}