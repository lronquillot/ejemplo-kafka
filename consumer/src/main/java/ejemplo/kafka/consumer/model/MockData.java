package ejemplo.kafka.consumer.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MockData {
    private String id;
    private String descripcion;
    private BigDecimal monto;
}
