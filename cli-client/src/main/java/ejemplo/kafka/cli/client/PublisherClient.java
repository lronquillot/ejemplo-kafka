package ejemplo.kafka.cli.client;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.PostExchange;

public interface PublisherClient {

    @PostExchange("/publish/simple")
    String publishSimple(@RequestBody String message);

    @PostExchange("/publish/database")
    String publishDatabase(@RequestBody String message);

    @PostExchange("/publish/replica")
    String publishReplica(@RequestBody String message);

    @PostExchange("/publish-error")
    String publishError();
}
