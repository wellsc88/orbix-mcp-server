package com.well.tech.mcp.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class GeneralTools {

    private static final ZoneId ZONE_ID =
            ZoneId.of("America/Sao_Paulo");

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @McpTool(
            name = "greet_user",
            description = "Greets a user by their name"
    )
    public String greetUser(
            @McpToolParam(
                    description = "Name of the user",
                    required = true
            ) String name
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "User name cannot be empty"
            );
        }

        return "Hello, " + name.trim() +
                "! Welcome to Orbix.";
    }

    @McpTool(
            name = "get_current_time",
            description = "Returns the current date and time in Sao Paulo"
    )
    public String getCurrentTime() {

        return LocalDateTime.now(ZONE_ID)
                .format(DATE_FORMATTER);
    }
}