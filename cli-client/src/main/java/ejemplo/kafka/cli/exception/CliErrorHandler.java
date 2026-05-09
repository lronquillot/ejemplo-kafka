package ejemplo.kafka.cli.exception;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientResponseException;

@Component
public class CliErrorHandler {

    public void handle(Exception e) {
        System.out.println("\n---------------------------------------------");
        if (e instanceof RestClientResponseException restEx) {
            System.out.println("[ERROR DE API] Código: " + restEx.getStatusCode());
            System.out.println("[DETALLE] -> " + restEx.getResponseBodyAsString());
        } else {
            System.out.println("[ERROR INESPERADO] -> " + e.getMessage());
        }
        System.out.println("---------------------------------------------");
    }
}
