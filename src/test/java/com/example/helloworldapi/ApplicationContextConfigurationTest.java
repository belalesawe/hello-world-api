package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests that the application context loads successfully with configuration.
 */
@SpringBootTest
class ApplicationContextConfigurationTest {

    @Autowired
    private Environment environment;

    @Test
    void shouldLoadApplicationContextSuccessfully() {
        assertThat(environment).isNotNull();
    }

    @Test
    void shouldHaveServerPortPropertyDefined() {
        // Verifies that server.port property is available in the environment
        assertThat(environment.containsProperty("server.port")).isTrue();
    }
}
