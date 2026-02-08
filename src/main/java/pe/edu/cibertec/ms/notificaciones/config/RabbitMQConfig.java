package pe.edu.cibertec.ms.notificaciones.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Mismos nombres que en ms-citas
    public static final String EXCHANGE_NAME = "optica.exchange";
    public static final String QUEUE_CITAS = "optica.citas.queue";
    public static final String ROUTING_KEY_CITAS = "optica.citas";

    /**
     * Exchange tipo Topic
     */
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    /**
     * Cola para escuchar eventos de citas
     */
    @Bean
    public Queue citasQueue() {
        return new Queue(QUEUE_CITAS, true);
    }

    /**
     * Binding entre exchange y cola
     */
    @Bean
    public Binding binding(Queue citasQueue, TopicExchange exchange) {
        return BindingBuilder
                .bind(citasQueue)
                .to(exchange)
                .with(ROUTING_KEY_CITAS);
    }

    /**
     * Convertidor JSON
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}