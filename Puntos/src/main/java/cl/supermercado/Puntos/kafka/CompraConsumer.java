package cl.supermercado.Puntos.kafka;

import cl.supermercado.Puntos.service.PuntosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class CompraConsumer {
    @Autowired
    private PuntosService puntosService;

    @KafkaListener(topics = "compras-topic", groupId = "puntos-group")
    public void escucharCompra(String mensaje) {
        //Mensajes para usuario compra
        String[] partes = mensaje.split(",");
        Long usuarioId = Long.parseLong(partes[0].split(":")[1]);
        Double monto = Double.parseDouble(partes[1].split(":")[1]);

        puntosService.asignarPuntos(usuarioId, monto);

        System.out.println("Puntos asignados al usuario " + usuarioId);
        // integracion con Notificaciones para dar a saber al usuario la asignacion de puntos
    }
}