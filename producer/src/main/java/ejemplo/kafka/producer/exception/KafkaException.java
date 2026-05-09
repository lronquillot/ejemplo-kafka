package ejemplo.kafka.producer.exception;

import lombok.Getter;

@Getter
public class KafkaException extends RuntimeException {
    private final String codigo;

    public KafkaException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }
}
