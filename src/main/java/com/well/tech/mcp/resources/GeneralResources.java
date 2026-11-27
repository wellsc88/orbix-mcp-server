package com.well.tech.mcp.resources;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

@Component
public class GeneralResources {

    @McpResource(
            uri = "orbix://about",
            name = "Orbix Information",
            description = "Provides general information about the Orbix platform",
            mimeType = "text/plain"
    )
    public String getAbout() {

        return """
                Orbix - Integration and Orchestration Platform

                Version: 0.0.1

                Description:
                Orbix is a platform designed to provide integrations
                and orchestration capabilities through the Model
                Context Protocol (MCP).

                Main capabilities:
                - MCP Tools
                - MCP Resources
                - MCP Prompts
                - External system integrations
                """;
    }

    @McpResource(
            uri = "orbix://capabilities/{category}",
            name = "Orbix Capabilities",
            description = "Provides information about a specific Orbix capability",
            mimeType = "text/plain"
    )
    public String getCapabilities(String category) {

        return switch (category.toLowerCase()) {
            case "tools" ->
                    "Tools allow AI applications to execute operations.";

            case "resources" ->
                    "Resources provide contextual information to AI applications.";

            case "prompts" ->
                    "Prompts provide reusable templates for AI interactions.";

            default ->
                    "No information available for category: " + category;
        };
    }
}