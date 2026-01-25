package com.example.helloworldapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnDefaultGreetingWhenNoNameProvided() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void shouldReturnCustomGreetingWhenNameProvided() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void shouldTrimWhitespaceFromNameParameter() throws Exception {
        mockMvc.perform(get("/").param("name", "  Alice  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsWhitespaceOnly() throws Exception {
        mockMvc.perform(get("/").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsEmptyString() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void shouldHandleSpecialCharactersInName() throws Exception {
        mockMvc.perform(get("/").param("name", "O'Reilly"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello O'Reilly!"));
    }

    @Test
    void shouldHandleUnicodeCharactersInName() throws Exception {
        mockMvc.perform(get("/").param("name", "世界"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello 世界!"));
    }

    @Test
    void shouldTrimWhitespaceWithUnicodeCharacters() throws Exception {
        mockMvc.perform(get("/").param("name", "  世界  "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello 世界!"));
    }
}
