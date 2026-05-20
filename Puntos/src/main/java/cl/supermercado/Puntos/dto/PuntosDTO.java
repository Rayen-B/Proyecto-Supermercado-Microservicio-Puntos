package cl.supermercado.Puntos.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PuntosDTO {
    private Long usuarioId;
    private Integer puntosAcumulados;
}
