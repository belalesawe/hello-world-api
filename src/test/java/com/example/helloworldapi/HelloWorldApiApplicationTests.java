package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the complete Spring Boot application.
 * Uses @SpringBootTest with WebEnvironment.RANDOM_PORT to validate the full stack
 * including Spring Boot autoconfiguration, embedded Tomcat, and JSON serialization.
 *
 * These tests complement the controller slice tests by exercising the complete
 * request/response cycle through the actual embedded server.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApiApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Test that the Spring Boot application context loads successfully.
     * This is a smoke test to ensure all beans wire up correctly.
     */
    @Test
    void contextLoads() {
        // If context fails to load, this test will fail with an exception
    }

    /**
     * Integration test: GET / without query parameter.
     * Validates the full request/response cycle through embedded Tomcat.
     */
    @Test
    void testHelloEndpointWithoutNameParameter() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }

    /**
     * Integration test: GET /?name=Alice with query parameter.
     * Validates parameter handling through the full stack.
     */
    @Test
    void testHelloEndpointWithNameParameter() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/?name=Alice",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello Alice!");
    }

    /**
     * Integration test: Whitespace trimming through the full stack.
     * URL encoding is handled by TestRestTemplate automatically.
     */
    @Test
    void testHelloEndpointWithWhitespaceTrimming() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/?name= Bob ",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello Bob!");
    }

    /**
     * Integration test: Empty string parameter.
     * Should return default "Hello World!" message.
     */
    @Test
    void testHelloEndpointWithEmptyParameter() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/?name=",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }

    /**
     * Integration test: Whitespace-only parameter.
     * Should be trimmed to empty and return default message.
     */
    @Test
    void testHelloEndpointWithWhitespaceOnlyParameter() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/?name=   ",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }

    /**
     * Integration test: Special characters and Unicode.
     * Validates proper encoding/decoding through the full HTTP stack.
     */
    @Test
    void testHelloEndpointWithUnicodeCharacters() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/?name=José",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello José!");
    }
}
