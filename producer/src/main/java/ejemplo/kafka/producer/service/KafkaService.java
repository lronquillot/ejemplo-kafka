package ejemplo.kafka.producer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ejemplo.kafka.producer.exception.KafkaException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class KafkaService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaService.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String topic, String message) {
        try {
            kafkaTemplate.send(topic, message).whenComplete((result, ex) -> {
                if (ex == null) {
                    logger.info("Mensaje enviado con éxito al tópico {}: {}", topic, message);
                } else {
                    logger.error("Error al enviar mensaje a Kafka: {}", ex.getMessage());
                }
            });
        } catch (Exception e) {
            throw new KafkaException("ERR-001", "Fallo técnico al intentar conectar con el broker");
        }
    }

    public void simulatedError() {
        logger.warn("Simulando error en el flujo de Kafka...");
        throw new KafkaException("ERR-999", "Error: Kafka no está disponible o el tópico es inválido");
    }
}
