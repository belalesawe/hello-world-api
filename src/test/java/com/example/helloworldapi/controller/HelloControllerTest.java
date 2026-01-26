package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller slice tests for HelloController.
 * Uses @WebMvcTest to load only the web layer for focused, fast testing.
 * Validates endpoint behavior without starting a full server.
 */
@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Test default greeting when no name parameter is provided.
     * Expected: GET / returns {"message":"Hello World!"} with 200 OK and application/json.
     */
    @Test
    void testDefaultGreeting() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test custom name parameter.
     * Expected: GET /?name=Alice returns {"message":"Hello Alice!"}.
     */
    @Test
    void testCustomNameAlice() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test custom name parameter with different name.
     * Expected: GET /?name=Bob returns {"message":"Hello Bob!"}.
     */
    @Test
    void testCustomNameBob() throws Exception {
        mockMvc.perform(get("/").param("name", "Bob"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Bob!"));
    }

    /**
     * Test whitespace trimming with leading and trailing spaces.
     * Expected: GET /?name=%20Alice%20 returns {"message":"Hello Alice!"}.
     */
    @Test
    void testWhitespaceTrimming() throws Exception {
        mockMvc.perform(get("/").param("name", " Alice "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test whitespace trimming with multiple leading spaces.
     * Expected: GET /?name=%20%20%20Bob returns {"message":"Hello Bob!"}.
     */
    @Test
    void testLeadingWhitespaceTrimming() throws Exception {
        mockMvc.perform(get("/").param("name", "   Bob"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Bob!"));
    }

    /**
     * Test whitespace trimming with multiple trailing spaces.
     * Expected: GET /?name=Charlie%20%20%20 returns {"message":"Hello Charlie!"}.
     */
    @Test
    void testTrailingWhitespaceTrimming() throws Exception {
        mockMvc.perform(get("/").param("name", "Charlie   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Charlie!"));
    }

    /**
     * Test empty name parameter after trimming.
     * Expected: GET /?name=%20%20 returns {"message":"Hello World!"}.
     */
    @Test
    void testEmptyNameAfterTrimming() throws Exception {
        mockMvc.perform(get("/").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test empty name parameter.
     * Expected: GET /?name= returns {"message":"Hello World!"}.
     */
    @Test
    void testEmptyNameParameter() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }
}
