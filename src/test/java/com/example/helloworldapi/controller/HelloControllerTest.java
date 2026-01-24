package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller slice tests for HelloController.
 * Uses @WebMvcTest to test the controller in isolation with MockMvc.
 */
@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void greet_withoutNameParameter_returnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void greet_withNameParameter_returnsPersonalizedGreeting() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void greet_withWhitespaceAroundName_trimsWhitespace() throws Exception {
        mockMvc.perform(get("/").param("name", "  Alice  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void greet_withOnlyWhitespace_returnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/").param("name", "    "))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void greet_withSpecialCharacters_handlesCorrectly() throws Exception {
        mockMvc.perform(get("/").param("name", "José García"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello José García!"));
    }

    @Test
    void greet_withEmptyString_returnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }
}
