package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller slice tests for HelloController using MockMvc.
 * These tests validate behavioral equivalence with the Flask application,
 * including endpoint behavior, parameter handling, trimming logic, and JSON serialization.
 */
@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Test: GET / without query parameters should return default greeting.
     * Expected: HTTP 200, Content-Type: application/json, Body: {"message":"Hello World!"}
     */
    @Test
    void testDefaultGreeting() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test: GET /?name=Alice should return personalized greeting.
     * Expected: HTTP 200, Body: {"message":"Hello Alice!"}
     */
    @Test
    void testCustomGreeting() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test: GET /?name=%20Alice%20 should trim whitespace from name parameter.
     * Expected: HTTP 200, Body: {"message":"Hello Alice!"}
     * This verifies that Java's trim() matches Python's strip() behavior.
     */
    @Test
    void testGreetingWithWhitespace() throws Exception {
        mockMvc.perform(get("/").param("name", "  Alice  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test: GET /?name= (empty string parameter) should return "Hello !".
     * Flask behavior: when name is present but empty, it strips to empty and returns "Hello !"
     * This is an edge case where the parameter exists but has no value.
     */
    @Test
    void testEmptyParameter() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello !"));
    }

    /**
     * Test: GET /?name=%20%20 (whitespace-only parameter) should return "Hello !".
     * Flask behavior: name.strip() on whitespace-only string results in empty string.
     * Expected: HTTP 200, Body: {"message":"Hello !"}
     */
    @Test
    void testWhitespaceOnlyParameter() throws Exception {
        mockMvc.perform(get("/").param("name", "    "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello !"));
    }

    /**
     * Test: Multiple name variations to ensure comprehensive coverage.
     * This test verifies that names with different characters work correctly.
     */
    @Test
    void testVariousNameValues() throws Exception {
        // Test with a longer name
        mockMvc.perform(get("/").param("name", "John Doe"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello John Doe!"));

        // Test with special characters
        mockMvc.perform(get("/").param("name", "Alice-Bob"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Alice-Bob!"));

        // Test with single character
        mockMvc.perform(get("/").param("name", "X"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello X!"));
    }

    /**
     * Test: Verify that leading/trailing whitespace is trimmed consistently.
     * Tests multiple whitespace scenarios to ensure comprehensive trimming behavior.
     */
    @Test
    void testWhitespaceTrimming() throws Exception {
        // Leading whitespace only
        mockMvc.perform(get("/").param("name", "   Bob"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Bob!"));

        // Trailing whitespace only
        mockMvc.perform(get("/").param("name", "Charlie   "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Charlie!"));

        // Mixed whitespace (tabs and spaces)
        mockMvc.perform(get("/").param("name", "\t  Diana  \t"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Diana!"));
    }
}
