package ejemplo.kafka.consumer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ejemplo.kafka.consumer.repository.MockRepository;
import reactor.core.publisher.Mono;
import java.time.Duration;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(ConsumerService.class);
    private final MockRepository bankRepository;

    public void processTransaction(String message) {
        logger.info("[SERVICE] Iniciando procesamiento para el mensaje: {}", message);

        // En los flujos reales de kafka una buena practica es usar los procesos asincronos 
        // para simular este escenario genere un repository con WebFlux para que el flujo se pueda ver lo mas parecido a un sistema real.
        bankRepository.findById(message)
            .delayElement(Duration.ofMillis(500)) // Simula tiempo de respuesta de BD
            .flatMap(data -> {
                logger.info("[SERVICE] Datos recuperados: {}", data);
                // Simulamos que despues de recuperar un dato de la BD hacemos un POST a otro servicio externo. 
                return callExternalService(data);
            })
            .subscribe(
                success -> logger.info("[SERVICE] Flujo de negocio completado con éxito"),
                error -> logger.error("[SERVICE] Error en el flujo de negocio: {}", error.getMessage())
            );
    }

    private Mono<String> callExternalService(Object data) {
        logger.info("[SERVICE] Simulando POST a servicio externo con datos: {}", data);
        return Mono.just("OK - 201 Created");
    }
}
