package pe.edu.cibertec.ms.notificaciones.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import pe.edu.cibertec.ms.notificaciones.dto.CitaEventoDTO;
import pe.edu.cibertec.ms.notificaciones.service.NotificacionService;

/**
 * Listener que escucha eventos de citas desde RabbitMQ
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CitaEventoListener {

    private final NotificacionService notificacionService;

    /**
     * Escucha mensajes de la cola de citas
     */
    @RabbitListener(queues = "optica.citas.queue")
    public void procesarEventoCita(CitaEventoDTO evento) {
        log.info("📩 Evento recibido desde RabbitMQ");
        log.info("   Tipo: {}", evento.getTipoEvento());
        log.info("   Número de Cita: {}", evento.getNumeroCita());
        log.info("   Usuario ID: {}", evento.getIdUsuario());
        log.info("   Fecha: {} {}", evento.getFechaCita(), evento.getHoraCita());
        log.info("   Servicio: {}", evento.getNombreServicio());
        log.info("   Sucursal: {}", evento.getNombreSucursal());

        try {
            // Procesar el evento según su tipo
            switch (evento.getTipoEvento()) {
                case "CREADA":
                    notificacionService.enviarNotificacionCitaCreada(evento);
                    break;
                case "ACTUALIZADA":
                    notificacionService.enviarNotificacionCitaActualizada(evento);
                    break;
                case "CANCELADA":
                    notificacionService.enviarNotificacionCitaCancelada(evento);
                    break;
                default:
                    log.warn("⚠️ Tipo de evento desconocido: {}", evento.getTipoEvento());
            }
        } catch (Exception e) {
            log.error("❌ Error al procesar evento: {}", e.getMessage(), e);
        }
    }
}