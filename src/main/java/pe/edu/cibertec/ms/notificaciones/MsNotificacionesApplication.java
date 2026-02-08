package pe.edu.cibertec.ms.notificaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsNotificacionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsNotificacionesApplication.class, args);
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("🚀 MS-NOTIFICACIONES iniciado correctamente");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("👂 Escuchando eventos de RabbitMQ...");
        System.out.println("📧 Simulación de notificaciones activada");
        System.out.println("🐰 RabbitMQ: Consumidor de eventos configurado");
        System.out.println("📡 Cola: optica.citas.queue");
        System.out.println("═══════════════════════════════════════════════════════");
    }
}