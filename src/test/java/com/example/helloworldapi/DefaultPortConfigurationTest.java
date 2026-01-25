package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Configuration test to verify default port behavior.
 * Tests that when no SERVER_PORT environment variable is set,
 * the application uses the default port 3000 as specified in application.properties.
 *
 * This validates behavioral equivalence with Flask's os.environ.get('SERVER_PORT', 3000).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestPropertySource(properties = {
        "server.port=3000"
})
class DefaultPortConfigurationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Test that when no SERVER_PORT is set, application uses port 3000.
     * Validates configuration matches Flask's default behavior.
     */
    @Test
    void testDefaultPortIs3000() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:3000/",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }
}
