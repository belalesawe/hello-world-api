package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the Hello World API using SpringBootTest.
 * These tests validate the complete application stack including embedded Tomcat,
 * Spring Boot auto-configuration, and the full request-response cycle.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApiApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String getBaseUrl() {
        return "http://localhost:" + port;
    }

    @Test
    void contextLoads() {
        // Verifies that the Spring application context loads successfully
    }

    @Test
    void shouldReturnDefaultGreetingWhenNoNameProvided() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/",
                GreetingResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello World!");
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
    }

    @Test
    void shouldReturnCustomGreetingWhenNameProvided() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name=Alice",
                GreetingResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello Alice!");
    }

    @Test
    void shouldTrimWhitespaceFromName() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name={name}",
                GreetingResponse.class,
                "  Alice  "
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello Alice!");
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsEmpty() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name=",
                GreetingResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello World!");
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsWhitespaceOnly() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name={name}",
                GreetingResponse.class,
                "   "
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello World!");
    }

    @Test
    void shouldHandleSpecialCharactersInName() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name=José",
                GreetingResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello José!");
    }

    @Test
    void shouldHandleMultipleWordsInName() {
        ResponseEntity<GreetingResponse> response = restTemplate.getForEntity(
                getBaseUrl() + "/?name={name}",
                GreetingResponse.class,
                "Alice Smith"
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo("Hello Alice Smith!");
    }

    /**
     * Response DTO for deserialization in integration tests.
     * This mirrors the GreetingResponse record in HelloController.
     */
    record GreetingResponse(String message) {
    }
}
