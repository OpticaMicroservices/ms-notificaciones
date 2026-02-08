package pe.edu.cibertec.ms.notificaciones.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.ms.notificaciones.dto.CitaEventoDTO;

import java.time.format.DateTimeFormatter;

/**
 * Servicio para simular el envío de notificaciones
 * En producción, aquí se integraría con servicios de email, SMS, etc.
 */
@Service
@Slf4j
public class NotificacionService {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    /**
     * Simula envío de notificación cuando se crea una cita
     */
    public void enviarNotificacionCitaCreada(CitaEventoDTO evento) {
        log.info("═══════════════════════════════════════════════════════");
        log.info("📧 ENVIANDO NOTIFICACIÓN DE CONFIRMACIÓN");
        log.info("═══════════════════════════════════════════════════════");
        log.info("📌 Cita Nro: {}", evento.getNumeroCita());
        log.info("👤 Usuario ID: {}", evento.getIdUsuario());
        log.info("📅 Fecha: {}", evento.getFechaCita().format(dateFormatter));
        log.info("🕐 Hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("🏥 Servicio: {} ({} minutos)", evento.getNombreServicio(), evento.getDuracionMinutos());
        log.info("📍 Sucursal: {}", evento.getNombreSucursal());
        log.info("🗺️  Dirección: {}", evento.getDireccionSucursal());
        log.info("📞 Teléfono: {}", evento.getTelefonoSucursal());
        log.info("───────────────────────────────────────────────────────");
        log.info("💌 CONTENIDO DEL EMAIL/SMS:");
        log.info("───────────────────────────────────────────────────────");
        log.info("Estimado cliente,");
        log.info("");
        log.info("Su cita ha sido agendada exitosamente.");
        log.info("Detalles de la cita:");
        log.info("  - Número de cita: {}", evento.getNumeroCita());
        log.info("  - Servicio: {}", evento.getNombreServicio());
        log.info("  - Duración: {} minutos", evento.getDuracionMinutos());
        log.info("  - Fecha: {}", evento.getFechaCita().format(dateFormatter));
        log.info("  - Hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("  - Sucursal: {}", evento.getNombreSucursal());
        log.info("  - Dirección: {}", evento.getDireccionSucursal());
        log.info("  - Teléfono: {}", evento.getTelefonoSucursal());
        if (evento.getNotas() != null && !evento.getNotas().isEmpty()) {
            log.info("  - Notas: {}", evento.getNotas());
        }
        log.info("");
        log.info("Por favor, llegue 10 minutos antes de su cita.");
        log.info("");
        log.info("Atentamente,");
        log.info("Visum Óptica");
        log.info("═══════════════════════════════════════════════════════");
        log.info("✅ Notificación de confirmación enviada");
        log.info("═══════════════════════════════════════════════════════");
    }

    /**
     * Simula envío de notificación cuando se actualiza una cita
     */
    public void enviarNotificacionCitaActualizada(CitaEventoDTO evento) {
        log.info("═══════════════════════════════════════════════════════");
        log.info("📧 ENVIANDO NOTIFICACIÓN DE ACTUALIZACIÓN");
        log.info("═══════════════════════════════════════════════════════");
        log.info("📌 Cita Nro: {}", evento.getNumeroCita());
        log.info("👤 Usuario ID: {}", evento.getIdUsuario());
        log.info("📅 Nueva fecha: {}", evento.getFechaCita().format(dateFormatter));
        log.info("🕐 Nueva hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("🏥 Servicio: {}", evento.getNombreServicio());
        log.info("📍 Sucursal: {}", evento.getNombreSucursal());
        log.info("───────────────────────────────────────────────────────");
        log.info("💌 CONTENIDO DEL EMAIL/SMS:");
        log.info("───────────────────────────────────────────────────────");
        log.info("Estimado cliente,");
        log.info("");
        log.info("Su cita ha sido actualizada.");
        log.info("Nuevos detalles:");
        log.info("  - Número de cita: {}", evento.getNumeroCita());
        log.info("  - Servicio: {}", evento.getNombreServicio());
        log.info("  - Fecha: {}", evento.getFechaCita().format(dateFormatter));
        log.info("  - Hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("  - Sucursal: {}", evento.getNombreSucursal());
        log.info("");
        log.info("Si tiene alguna duda, no dude en contactarnos.");
        log.info("");
        log.info("Atentamente,");
        log.info("Visum Óptica");
        log.info("═══════════════════════════════════════════════════════");
        log.info("✅ Notificación de actualización enviada");
        log.info("═══════════════════════════════════════════════════════");
    }

    /**
     * Simula envío de notificación cuando se cancela una cita
     */
    public void enviarNotificacionCitaCancelada(CitaEventoDTO evento) {
        log.info("═══════════════════════════════════════════════════════");
        log.info("📧 ENVIANDO NOTIFICACIÓN DE CANCELACIÓN");
        log.info("═══════════════════════════════════════════════════════");
        log.info("📌 Cita Nro: {}", evento.getNumeroCita());
        log.info("👤 Usuario ID: {}", evento.getIdUsuario());
        log.info("📅 Cita cancelada del: {}", evento.getFechaCita().format(dateFormatter));
        log.info("🕐 Hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("🏥 Servicio: {}", evento.getNombreServicio());
        log.info("───────────────────────────────────────────────────────");
        log.info("💌 CONTENIDO DEL EMAIL/SMS:");
        log.info("───────────────────────────────────────────────────────");
        log.info("Estimado cliente,");
        log.info("");
        log.info("Su cita ha sido cancelada.");
        log.info("Detalles de la cita cancelada:");
        log.info("  - Número de cita: {}", evento.getNumeroCita());
        log.info("  - Servicio: {}", evento.getNombreServicio());
        log.info("  - Fecha: {}", evento.getFechaCita().format(dateFormatter));
        log.info("  - Hora: {}", evento.getHoraCita().format(timeFormatter));
        log.info("  - Sucursal: {}", evento.getNombreSucursal());
        log.info("");
        log.info("Si desea reagendar, puede hacerlo a través de nuestra página web");
        log.info("o contactándonos al {}", evento.getTelefonoSucursal());
        log.info("");
        log.info("Atentamente,");
        log.info("Visum Óptica");
        log.info("═══════════════════════════════════════════════════════");
        log.info("✅ Notificación de cancelación enviada");
        log.info("═══════════════════════════════════════════════════════");
    }
}