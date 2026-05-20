package cl.supermercado.Puntos.controller;

import cl.supermercado.Puntos.dto.PuntosDTO;
import cl.supermercado.Puntos.model.Puntos;
import cl.supermercado.Puntos.service.PuntosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/puntos")
public class PuntosController {
    @Autowired
    private PuntosService puntosService;

    @PostMapping("/asignar")
    public ResponseEntity<PuntosDTO> asignar(@RequestParam Long usuarioId, @RequestParam Double montoCompra) {
        Puntos puntos = puntosService.asignarPuntos(usuarioId, montoCompra);
        return ResponseEntity.ok(new PuntosDTO(puntos.getUsuarioId(), puntos.getPuntosAcumulados()));
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<PuntosDTO> consultar(@PathVariable Long usuarioId) {
        Optional<Puntos> puntos = puntosService.consultarPuntos(usuarioId);
        return puntos.map(p -> ResponseEntity.ok(new PuntosDTO(p.getUsuarioId(), p.getPuntosAcumulados())))
                .orElse(ResponseEntity.notFound().build());
    }
}