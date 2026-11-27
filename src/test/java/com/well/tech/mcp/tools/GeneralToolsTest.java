package com.well.tech.mcp.tools;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneralToolsTest {

    private final GeneralTools tools = new GeneralTools();

    @Test
    void shouldGreetUser() {
        String result = tools.greetUser("John Doe");

        assertEquals(
                "Hello, John Doe! Welcome to Orbix.",
                result
        );
    }

    @Test
    void shouldRejectEmptyName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> tools.greetUser(" ")
        );
    }

    @Test
    void shouldReturnCurrentTime() {
        String result = tools.getCurrentTime();

        assertNotNull(result);
        assertFalse(result.isBlank());
    }
}