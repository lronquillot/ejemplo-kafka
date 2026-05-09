package ejemplo.kafka.consumer.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ejemplo.kafka.consumer.service.ConsumerService;

@Component
public class MessageListener {

    private static final Logger logger = LoggerFactory.getLogger(MessageListener.class);
    private final ConsumerService bankService;

    public MessageListener(ConsumerService bankService) {
        this.bankService = bankService;
    }

    // El nombre por defecto del grupo es el del nombre definido en application.properties
    // spring.kafka.consumer.group-id=consumer-group
    @KafkaListener(topics = "simple-test")
    public void listenSimple(String message) {
        logger.info("=================================================");
        logger.info("[LISTENER] Recibido en simple-test: {}", message);
        logger.info("=================================================");
    }

    @KafkaListener(topics = "test-database")
    public void listenWithBusinessLogic(String message) {
        logger.info("=================================================");
        logger.info("[LISTENER] Recibido en test-database: {}", message);
        bankService.processTransaction(message);
        logger.info("=================================================");
    }

    @KafkaListener(topics = "replica-test", groupId = "auditoria-group")
    public void listenReplicaAuditoria(String message) {
        logger.info("*************************************************");
        logger.info("[AUDITORIA] Mensaje recibido: {}", message);
        // Aqui iria la logica para procesar los datos de auditoria.
        logger.info("*************************************************");
    }

    @KafkaListener(topics = "replica-test", groupId = "transaccion-group")
    public void listenReplicaTransaccion(String message) {
        logger.info("*************************************************");
        logger.info("[TRANSACCION] Mensaje recibido: {}", message);
        // Aqui iria la logica para procesar la transacción.
        logger.info("*************************************************");
    }
}
