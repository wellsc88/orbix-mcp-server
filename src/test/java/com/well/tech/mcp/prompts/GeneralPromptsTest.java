
package com.well.tech.mcp.prompts;

import io.modelcontextprotocol.spec.McpSchema;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneralPromptsTest {

    private final GeneralPrompts prompts = new GeneralPrompts();

    @Test
    void shouldGenerateCodeReviewPrompt() {
        McpSchema.GetPromptResult result =
                prompts.codeReview("public class Example {}");

        assertNotNull(result);
        assertNotNull(result.messages());
        assertFalse(result.messages().isEmpty());
    }

    @Test
    void shouldGenerateCodeExplanationPrompt() {
        McpSchema.GetPromptResult result =
                prompts.explainCode("public class Example {}");

        assertNotNull(result);
        assertNotNull(result.messages());
        assertFalse(result.messages().isEmpty());
    }
}