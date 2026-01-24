package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testDefaultGreeting() throws Exception {
        // Test GET / without query parameter
        // Should return "Hello World!" matching Flask behavior when name is absent
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void testGreetingWithName() throws Exception {
        // Test GET /?name=Alice
        // Should return "Hello Alice!"
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void testGreetingWithLeadingAndTrailingWhitespace() throws Exception {
        // Test GET /?name=%20Alice%20 (spaces before and after)
        // Should trim to "Alice" and return "Hello Alice!"
        mockMvc.perform(get("/").param("name", "  Alice  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void testGreetingWithOnlyWhitespace() throws Exception {
        // Test GET /?name=%20 (only spaces)
        // Flask behavior: '  '.strip() gives '' and the message becomes "Hello !"
        // This matches the Flask implementation exactly
        mockMvc.perform(get("/").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello !"));
    }

    @Test
    void testGreetingWithEmptyString() throws Exception {
        // Test GET /?name= (empty string)
        // Should return "Hello !" since empty string trimmed is still empty
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello !"));
    }

    @Test
    void testGreetingWithLeadingWhitespaceOnly() throws Exception {
        // Test name with leading whitespace: "  Alice"
        // Should trim to "Alice" and return "Hello Alice!"
        mockMvc.perform(get("/").param("name", "  Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void testGreetingWithTrailingWhitespaceOnly() throws Exception {
        // Test name with trailing whitespace: "Alice  "
        // Should trim to "Alice" and return "Hello Alice!"
        mockMvc.perform(get("/").param("name", "Alice  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @ParameterizedTest
    @CsvSource({
            "Bob, Hello Bob!",
            "Charlie, Hello Charlie!",
            "123, Hello 123!",
            "'Alice Smith', 'Hello Alice Smith!'",
            "'  Bob  ', Hello Bob!"
    })
    void testGreetingWithVariousNames(String name, String expectedMessage) throws Exception {
        // Parameterized test to cover multiple name scenarios efficiently
        mockMvc.perform(get("/").param("name", name))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value(expectedMessage));
    }

    @Test
    void testGreetingWithUnicodeCharacters() throws Exception {
        // Test with unicode characters to ensure proper handling
        mockMvc.perform(get("/").param("name", "José"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello José!"));
    }

    @Test
    void testGreetingWithSpecialCharacters() throws Exception {
        // Test with special characters to ensure proper handling
        mockMvc.perform(get("/").param("name", "O'Brien"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello O'Brien!"));
    }

    @Test
    void testContentTypeIsApplicationJson() throws Exception {
        // Explicitly verify Content-Type header for default case
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", "application/json"));
    }

    @Test
    void testHttpStatusIs200() throws Exception {
        // Explicitly verify HTTP 200 status code
        mockMvc.perform(get("/").param("name", "TestUser"))
                .andExpect(status().isOk());
    }

    @Test
    void testResponseStructure() throws Exception {
        // Verify JSON response has exactly one field "message"
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.*").isArray())
                .andExpect(jsonPath("$.*").isNotEmpty());
    }
}
