package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the Hello World API using @SpringBootTest.
 * These tests exercise the full application stack with an embedded server.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private Environment environment;

    @Test
    void contextLoads() {
        // Verify the application context loads successfully
        assertThat(environment).isNotNull();
    }

    @Test
    void shouldReturnDefaultMessageThroughFullStack() {
        String url = "http://localhost:" + port + "/";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello World!");
    }

    @Test
    void shouldReturnCustomMessageThroughFullStack() {
        String url = "http://localhost:" + port + "/?name=Alice";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello Alice!");
    }

    @Test
    void shouldTrimWhitespaceThroughFullStack() {
        String url = "http://localhost:" + port + "/?name=  Alice  ";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Hello Alice!");
    }

    @Test
    void shouldReturnJsonContentType() {
        String url = "http://localhost:" + port + "/";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

        assertThat(response.getHeaders().getContentType()).isNotNull();
        assertThat(response.getHeaders().getContentType().toString()).contains("application/json");
    }

    @Test
    void shouldRespectServerPortConfiguration() {
        // Verify that the server is running on a dynamically assigned port
        // This test confirms that server.port configuration is working
        assertThat(port).isGreaterThan(0);
        assertThat(environment.getProperty("local.server.port")).isEqualTo(String.valueOf(port));
    }

}
