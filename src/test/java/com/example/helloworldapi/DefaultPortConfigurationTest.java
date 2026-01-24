package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test to verify default port configuration (3000) when SERVER_PORT is not set.
 * This test runs without any custom property source, relying on the default application.properties.
 * Uses NONE environment to avoid port binding conflicts during parallel test execution.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class DefaultPortConfigurationTest {

    @Autowired
    private Environment environment;

    @Test
    void shouldUseDefaultPort3000WhenServerPortNotSet() {
        String serverPort = environment.getProperty("server.port");
        // The default from application.properties should be 3000
        assertThat(serverPort).isEqualTo("3000");
    }

}
