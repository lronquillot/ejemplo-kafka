package ejemplo.kafka.producer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@EmbeddedKafka(
    partitions = 1, 
    topics = {"simple-test", "test-database", "replica-test"}
)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class PublisherIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void testPublishSimple() throws Exception {
        String mensaje = "Hola mundo";
        mockMvc.perform(post("/publish/simple")
            .content(mensaje)
            .contentType(MediaType.TEXT_PLAIN))
            .andExpect(status().isOk());
    }

    @Test
    void testPublishDatabase() throws Exception {
        String mensaje = "USER-123";
        mockMvc.perform(post("/publish/database")
            .content(mensaje)
            .contentType(MediaType.TEXT_PLAIN))
            .andExpect(status().isOk());
    }

    @Test
    void testPublishReplica() throws Exception {
        String mensaje = "USER-456";
        mockMvc.perform(post("/publish/replica")
            .content(mensaje)
            .contentType(MediaType.TEXT_PLAIN))
            .andExpect(status().isOk());
    }

    @Test
    void testPublishError() throws Exception {
        mockMvc.perform(post("/publish-error")
            .contentType(MediaType.TEXT_PLAIN))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.codigo").value("ERR-999"))
            .andExpect(jsonPath("$.causa").exists());
    }
}
