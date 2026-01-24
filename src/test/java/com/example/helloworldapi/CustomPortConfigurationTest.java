package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test to verify custom port configuration when SERVER_PORT is set.
 * Uses @TestPropertySource to simulate the SERVER_PORT environment variable.
 * Uses NONE environment to avoid port binding conflicts during parallel test execution.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@TestPropertySource(properties = "SERVER_PORT=4000")
class CustomPortConfigurationTest {

    @Autowired
    private Environment environment;

    @Test
    void shouldUseCustomPortWhenServerPortIsSet() {
        String serverPort = environment.getProperty("server.port");
        // When SERVER_PORT is set to 4000, server.port should be 4000
        assertThat(serverPort).isEqualTo("4000");
    }

}
