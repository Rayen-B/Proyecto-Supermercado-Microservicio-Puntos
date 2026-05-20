package cl.supermercado.Puntos.service;

import cl.supermercado.Puntos.model.Puntos;
import java.util.Optional;

public interface PuntosService {
    Puntos asignarPuntos(Long usuarioId, Double montoCompra);
    Optional<Puntos> consultarPuntos(Long usuarioId);
}