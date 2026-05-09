package ejemplo.kafka.consumer.repository;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import ejemplo.kafka.consumer.model.MockData;
import reactor.core.publisher.Mono;

@Repository
public class MockRepository {
    private static final Logger logger = LoggerFactory.getLogger(MockRepository.class);

    public Mono<MockData> findById(String id) {
        logger.info("[MOCK DB] Consultando datos para el ID: {}", id);
        return Mono.just(new MockData(id, "Descripción de la transacción", BigDecimal.valueOf(100.00)));
    }
}
