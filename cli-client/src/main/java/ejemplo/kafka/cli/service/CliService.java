package ejemplo.kafka.cli.service;

import org.springframework.stereotype.Service;
import ejemplo.kafka.cli.client.PublisherClient;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CliService {

    private final PublisherClient publisherClient;

    public String callAPI(String endpoint, String message) {
        return switch (endpoint) {
            case "/publish/simple" -> publisherClient.publishSimple(message);
            case "/publish/database" -> publisherClient.publishDatabase(message);
            case "/publish/replica" -> publisherClient.publishReplica(message);
            default -> "Endpoint no soportado";
        };
    }

    public String forceError() {
        return publisherClient.publishError();
    }
}
