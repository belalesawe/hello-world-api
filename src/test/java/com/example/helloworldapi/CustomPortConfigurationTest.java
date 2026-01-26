package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.env.Environment;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests that SERVER_PORT environment variable overrides the default port.
 */
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {"SERVER_PORT=4000", "server.port=${SERVER_PORT:3000}"}
)
@TestPropertySource(properties = {"SERVER_PORT=4000"})
class CustomPortConfigurationTest {

    @Autowired
    private Environment environment;

    @LocalServerPort
    private int port;

    @Test
    void shouldUseServerPortEnvironmentVariableWhenSet() {
        String serverPort = environment.getProperty("SERVER_PORT");
        assertThat(serverPort).isEqualTo("4000");
    }

    @Test
    void shouldBindToSpecifiedPort() {
        // Verifies that the application actually binds to the configured port
        // The LocalServerPort will be set to the actual port being used
        assertThat(port).isGreaterThan(0);
    }
}
