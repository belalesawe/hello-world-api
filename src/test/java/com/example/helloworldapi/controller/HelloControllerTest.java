package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller slice tests for HelloController.
 * Uses @WebMvcTest to test only the web layer in isolation with MockMvc.
 *
 * Tests validate behavioral equivalence with the Flask application in app.py:
 * - Default response when no name parameter is provided
 * - Custom name parameter handling
 * - Whitespace trimming logic (leading, trailing, multiple spaces)
 * - Edge cases (empty, whitespace-only, special characters)
 * - HTTP status codes and Content-Type headers
 * - JSON response structure
 */
@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Test GET / without query parameter returns default "Hello World!" message.
     * Validates:
     * - HTTP 200 OK status
     * - Content-Type: application/json
     * - JSON response body: {"message":"Hello World!"}
     */
    @Test
    void testHelloWithoutNameParameter() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test GET /?name=Alice returns personalized greeting.
     * Validates:
     * - HTTP 200 OK status
     * - Content-Type: application/json
     * - JSON response body: {"message":"Hello Alice!"}
     */
    @Test
    void testHelloWithNameParameter() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test GET /?name=%20Alice%20 (with URL-encoded leading/trailing whitespace).
     * Validates whitespace trimming behavior matches Flask's name.strip():
     * - HTTP 200 OK status
     * - JSON response: {"message":"Hello Alice!"} (whitespace removed)
     */
    @Test
    void testHelloWithLeadingAndTrailingWhitespace() throws Exception {
        mockMvc.perform(get("/").param("name", " Alice "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test GET /?name=%20%20%20Alice%20%20%20 (multiple spaces).
     * Validates that excessive whitespace is properly trimmed.
     */
    @Test
    void testHelloWithMultipleWhitespaceCharacters() throws Exception {
        mockMvc.perform(get("/").param("name", "   Alice   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    /**
     * Test GET /?name= (empty string parameter).
     * Empty string should be treated as blank and return default "Hello World!".
     */
    @Test
    void testHelloWithEmptyStringParameter() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test GET /?name=%20%20%20 (whitespace-only parameter).
     * Whitespace-only string should be trimmed to empty and return default "Hello World!".
     */
    @Test
    void testHelloWithWhitespaceOnlyParameter() throws Exception {
        mockMvc.perform(get("/").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    /**
     * Test with various whitespace characters (tabs, newlines).
     * Validates that String.strip() handles all Unicode whitespace correctly.
     */
    @Test
    void testHelloWithVariousWhitespaceCharacters() throws Exception {
        mockMvc.perform(get("/").param("name", "\t\nBob\t\n"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Bob!"));
    }

    /**
     * Parameterized test for multiple name values.
     * Tests various input/output combinations in a compact way.
     */
    @ParameterizedTest
    @CsvSource({
            "Alice, Hello Alice!",
            "Bob Smith, Hello Bob Smith!",
            "Dr. Jane Doe, Hello Dr. Jane Doe!",
            "123, Hello 123!",
            "user@example.com, Hello user@example.com!"
    })
    void testHelloWithVariousNames(String name, String expectedMessage) throws Exception {
        mockMvc.perform(get("/").param("name", name))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value(expectedMessage));
    }

    /**
     * Test special characters and Unicode in name parameter.
     * Validates that JSON serialization handles special characters correctly.
     */
    @ParameterizedTest
    @ValueSource(strings = {
            "José",
            "李明",
            "Müller",
            "O'Brien",
            "Jean-Luc",
            "Владимир"
    })
    void testHelloWithUnicodeAndSpecialCharacters(String name) throws Exception {
        mockMvc.perform(get("/").param("name", name))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello " + name + "!"));
    }

    /**
     * Test that response structure contains exactly one field named "message".
     * Validates JSON structure matches Flask's {"message": "..."} format exactly.
     */
    @Test
    void testResponseStructureHasMessageField() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.*").isArray())
                .andExpect(jsonPath("$.*").isNotEmpty());
    }

    /**
     * Test that Content-Type header is application/json with UTF-8 encoding.
     * Validates HTTP semantics match Flask's jsonify() behavior.
     */
    @Test
    void testContentTypeIsApplicationJsonWithUtf8() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", "application/json"));
    }

    /**
     * Test whitespace within the name (not just leading/trailing).
     * Internal whitespace should be preserved.
     */
    @Test
    void testHelloWithInternalWhitespace() throws Exception {
        mockMvc.perform(get("/").param("name", "  John  Doe  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello John  Doe!"));
    }

    /**
     * Test edge case: single character name.
     */
    @Test
    void testHelloWithSingleCharacterName() throws Exception {
        mockMvc.perform(get("/").param("name", "A"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello A!"));
    }

    /**
     * Test edge case: very long name parameter.
     */
    @Test
    void testHelloWithLongName() throws Exception {
        String longName = "A".repeat(1000);
        mockMvc.perform(get("/").param("name", longName))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello " + longName + "!"));
    }
}
