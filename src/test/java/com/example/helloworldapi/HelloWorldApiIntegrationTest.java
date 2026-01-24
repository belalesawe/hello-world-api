package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the Hello World API.
 * Uses @SpringBootTest to start the full application context and test end-to-end.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApiIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
        // Verify that the application context starts successfully
        assertThat(restTemplate).isNotNull();
    }

    @Test
    void greet_withoutNameParameter_returnsDefaultGreeting() {
        ResponseEntity<Map> response = restTemplate.getForEntity("/", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
        assertThat(response.getBody()).containsEntry("message", "Hello World!");
    }

    @Test
    void greet_withNameParameter_returnsPersonalizedGreeting() {
        ResponseEntity<Map> response = restTemplate.getForEntity("/?name=Alice", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("message", "Hello Alice!");
    }

    @Test
    void greet_withWhitespaceAroundName_trimsWhitespace() {
        // Pass literal whitespace - Spring will URL-encode it properly
        ResponseEntity<Map> response = restTemplate.getForEntity("/?name={name}", Map.class, "  Alice  ");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("message", "Hello Alice!");
    }

    @Test
    void greet_withOnlyWhitespace_returnsDefaultGreeting() {
        // Pass literal whitespace - Spring will URL-encode it properly
        ResponseEntity<Map> response = restTemplate.getForEntity("/?name={name}", Map.class, "    ");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("message", "Hello World!");
    }
}
