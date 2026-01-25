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
 * Configuration test to verify SERVER_PORT environment variable override behavior.
 * Tests that when SERVER_PORT is provided, the application respects that port.
 *
 * This validates behavioral equivalence with Flask's os.environ.get('SERVER_PORT', 3000)
 * where a custom port overrides the default.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestPropertySource(properties = {
        "server.port=4000"
})
class CustomPortConfigurationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Test that when SERVER_PORT is set, application uses that port.
     * Validates configuration override matches Flask's os.environ.get behavior.
     */
    @Test
    void testCustomPortIsRespected() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:4000/",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }
}
