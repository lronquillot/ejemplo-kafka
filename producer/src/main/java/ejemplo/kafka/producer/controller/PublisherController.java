package ejemplo.kafka.producer.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ejemplo.kafka.producer.service.KafkaService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class PublisherController {

    private final KafkaService kafkaService;

    @PostMapping("/publish/simple")
    public String publishSimple(@RequestBody String message) {
        String topic = "simple-test";
        kafkaService.sendMessage(topic, message);
        return "Mensaje enviado al tópico: " + topic;
    }

    @PostMapping("/publish/database")
    public String publishDatabase(@RequestBody String message) {
        String topic = "test-database";
        kafkaService.sendMessage(topic, message);
        return "Mensaje enviado al tópico: " + topic;
    }

    @PostMapping("/publish/replica")
    public String publishReplica(@RequestBody String message) {
        String topic = "replica-test";
        kafkaService.sendMessage(topic, message);
        return "Mensaje enviado al tópico de réplica: " + topic;
    }

    @PostMapping("/publish-error")
    public String publishError() {
        kafkaService.simulatedError();
        return null;
    }
}
