package com.example.helloworldapi.dto;

/**
 * Response DTO for the greeting endpoint.
 * Contains a single message field that holds the greeting text.
 */
public class HelloResponse {
    private final String message;

    /**
     * Constructs a new HelloResponse with the specified message.
     *
     * @param message the greeting message to return
     */
    public HelloResponse(String message) {
        this.message = message;
    }

    /**
     * Gets the greeting message.
     *
     * @return the greeting message
     */
    public String getMessage() {
        return message;
    }
}
