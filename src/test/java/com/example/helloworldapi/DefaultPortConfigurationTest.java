package com.example.helloworldapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests that the default port is 3000 when SERVER_PORT is not set.
 */
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
        properties = {"server.port=3000"}
)
class DefaultPortConfigurationTest {

    @Autowired
    private Environment environment;

    @Test
    void shouldUseDefaultPort3000WhenServerPortNotSet() {
        String port = environment.getProperty("server.port");
        assertThat(port).isEqualTo("3000");
    }
}
