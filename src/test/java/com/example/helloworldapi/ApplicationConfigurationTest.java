package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.env.Environment;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for application configuration, particularly SERVER_PORT handling.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationConfigurationTest {

    @LocalServerPort
    private int actualPort;

    @Autowired
    private Environment environment;

    @Test
    void serverPort_usesRandomPortInTestEnvironment() {
        // In RANDOM_PORT mode, Spring assigns a random available port
        // This test verifies the port is actually assigned and accessible
        assertThat(actualPort).isGreaterThan(0);
    }

    @Test
    void serverPort_propertyIsConfigurable() {
        // Verify that server.port property exists and can be resolved
        String serverPort = environment.getProperty("server.port");
        assertThat(serverPort).isNotNull();
    }

    /**
     * Nested test class to verify custom SERVER_PORT configuration.
     */
    @SpringBootTest(
            webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
            properties = "server.port=9999"
    )
    @TestPropertySource(properties = "server.port=9999")
    static class CustomPortTest {

        @Autowired
        private Environment environment;

        @Test
        void serverPort_respectsCustomConfiguration() {
            String port = environment.getProperty("server.port");
            assertThat(port).isEqualTo("9999");
        }
    }

    /**
     * Test verifying default port behavior.
     * Uses NONE webEnvironment to avoid starting the server, allowing us to verify
     * the property resolution without actually binding to a port.
     */
    @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
    static class DefaultPortTest {

        @Autowired
        private Environment environment;

        @Test
        void serverPort_defaultsTo3000WhenNotSet() {
            // The application.properties defines: server.port=${SERVER_PORT:3000}
            // When SERVER_PORT env var is not set, it should resolve to the default value of 3000
            String portProperty = environment.getProperty("server.port");
            assertThat(portProperty).isEqualTo("3000");
        }
    }
}
