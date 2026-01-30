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
    void testRootEndpointWithoutNameParameter() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void testRootEndpointWithNameParameter() throws Exception {
        mockMvc.perform(get("/").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Alice!"));
    }

    @Test
    void testRootEndpointWithWhitespaceInName() throws Exception {
        mockMvc.perform(get("/").param("name", " Bob "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello Bob!"));
    }

    @Test
    void testRootEndpointWithEmptyStringName() throws Exception {
        mockMvc.perform(get("/").param("name", ""))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }

    @Test
    void testRootEndpointWithWhitespaceOnlyName() throws Exception {
        mockMvc.perform(get("/").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World!"));
    }
}
