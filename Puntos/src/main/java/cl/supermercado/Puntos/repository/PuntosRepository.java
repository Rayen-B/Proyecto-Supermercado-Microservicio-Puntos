package cl.supermercado.Puntos.repository;

import cl.supermercado.Puntos.model.Puntos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PuntosRepository extends JpaRepository<Puntos, Long> {
    Optional<Puntos> findByUsuarioId(Long usuarioId);
}
