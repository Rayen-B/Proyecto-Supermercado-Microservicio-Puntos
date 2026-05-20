package cl.supermercado.Puntos.service.impl;

import cl.supermercado.Puntos.model.Puntos;
import cl.supermercado.Puntos.repository.PuntosRepository;
import cl.supermercado.Puntos.service.PuntosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PuntosServiceImpl implements PuntosService {
    @Autowired
    private PuntosRepository puntosRepository;

    @Override
    public Puntos asignarPuntos(Long usuarioId, Double montoCompra) {
        int puntosGanados = (int) (montoCompra / 100); // Regla de negocio: 1 punto por cada $100
        Optional<Puntos> existente = puntosRepository.findByUsuarioId(usuarioId);

        if (existente.isPresent()) {
            Puntos p = existente.get();
            p.setPuntosAcumulados(p.getPuntosAcumulados() + puntosGanados);
            return puntosRepository.save(p);
        } else {
            Puntos nuevo = new Puntos(null, usuarioId, puntosGanados);
            return puntosRepository.save(nuevo);
        }
    }

    @Override
    public Optional<Puntos> consultarPuntos(Long usuarioId) {
        return puntosRepository.findByUsuarioId(usuarioId);
    }
}
