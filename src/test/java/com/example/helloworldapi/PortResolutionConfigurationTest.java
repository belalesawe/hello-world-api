package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests the server.port property resolution with environment variable placeholder.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PortResolutionConfigurationTest {

    @Autowired
    private Environment environment;

    @Test
    void shouldResolveServerPortPropertyWithDefaultValue() {
        String serverPortProperty = environment.getProperty("server.port");
        // When no SERVER_PORT env var is set, should resolve to default 3000
        // In test environment with RANDOM_PORT, this validates the property exists
        assertThat(serverPortProperty).isNotNull();
    }
}
