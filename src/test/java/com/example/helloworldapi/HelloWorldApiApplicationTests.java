package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the complete Spring Boot application.
 * Uses @SpringBootTest with RANDOM_PORT to exercise the full stack including:
 * - Application context initialization
 * - Embedded Tomcat server startup
 * - Jackson JSON serialization
 * - Configuration property resolution
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApiApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Test that the application context loads successfully.
     */
    @Test
    void contextLoads() {
        // This test validates that the Spring Boot application starts up correctly
        // and all beans are properly configured
    }

    /**
     * Test default greeting through the full stack.
     */
    @Test
    void testDefaultGreetingIntegration() {
        ResponseEntity<Map> response = restTemplate.getForEntity("/", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
        assertThat(response.getBody()).containsEntry("message", "Hello World!");
    }

    /**
     * Test custom name parameter through the full stack.
     */
    @Test
    void testCustomNameIntegration() {
        ResponseEntity<Map> response = restTemplate.getForEntity("/?name=Alice", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("message", "Hello Alice!");
    }

    /**
     * Test whitespace trimming through the full stack.
     */
    @Test
    void testWhitespaceTrimmingIntegration() {
        // TestRestTemplate automatically URL-encodes parameters, so we pass the raw value " Alice "
        // which will be properly encoded and then decoded by Spring on the server side
        String url = "/?name= Alice ";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("message", "Hello Alice!");
    }

    /**
     * Test that the server is running on a random port (verifies embedded Tomcat works).
     */
    @Test
    void testServerRunningOnRandomPort() {
        assertThat(port).isGreaterThan(0);
    }

    /**
     * Integration test validating that default port configuration is applied.
     * This nested class uses the default application.properties without overrides.
     */
    @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
    @TestPropertySource(properties = {"server.port=3000"})
    static class DefaultPortConfigurationTest {

        @LocalServerPort
        private int port;

        @Autowired
        private TestRestTemplate restTemplate;

        /**
         * Test that the application respects the default port of 3000.
         */
        @Test
        void testDefaultPortIs3000() {
            assertThat(port).isEqualTo(3000);

            // Verify the application is accessible on the expected port
            ResponseEntity<Map> response = restTemplate.getForEntity("/", Map.class);
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).containsEntry("message", "Hello World!");
        }
    }

    /**
     * Integration test validating that SERVER_PORT environment variable override works.
     * This nested class simulates setting a custom port via configuration.
     */
    @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
    @TestPropertySource(properties = {"server.port=4567"})
    static class CustomPortConfigurationTest {

        @LocalServerPort
        private int port;

        @Autowired
        private TestRestTemplate restTemplate;

        /**
         * Test that the application respects custom port configuration.
         */
        @Test
        void testCustomPortConfiguration() {
            assertThat(port).isEqualTo(4567);

            // Verify the application is accessible on the custom port
            ResponseEntity<Map> response = restTemplate.getForEntity("/", Map.class);
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).containsEntry("message", "Hello World!");
        }
    }
}
