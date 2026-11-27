
package com.well.tech.mcp.prompts;

import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GeneralPrompts {

    @McpPrompt(
            name = "code_review",
            description = "Reviews source code and identifies potential improvements"
    )
    public McpSchema.GetPromptResult codeReview(
            @McpArg(
                    name = "code",
                    description = "Source code to review",
                    required = true
            ) String code
    ) {

        String message = """
                Act as an experienced software engineer.

                Review the following source code:

                %s

                Analyze the code considering:

                1. Code quality and readability.
                2. Potential bugs and logical errors.
                3. Performance.
                4. Security vulnerabilities.
                5. Best practices and design principles.

                Provide actionable recommendations.
                """.formatted(code);

        return McpSchema.GetPromptResult.builder(
                        List.of(
                                new McpSchema.PromptMessage(
                                        McpSchema.Role.ASSISTANT,
                                        McpSchema.TextContent.builder(message).build()
                                )
                        )
                )
                .description("Code review prompt")
                .build();
    }

    @McpPrompt(
            name = "explain_code",
            description = "Explains source code in a clear and structured way"
    )
    public McpSchema.GetPromptResult explainCode(
            @McpArg(
                    name = "code",
                    description = "Source code to explain",
                    required = true
            ) String code
    ) {

        String message = """
                Act as an experienced programming instructor.

                Explain the following source code:

                %s

                Your explanation should cover:

                1. What the code does.
                2. How it works.
                3. The main classes and methods.
                4. Important programming concepts.
                5. A practical example when appropriate.

                Use clear and accessible language.
                """.formatted(code);

        return McpSchema.GetPromptResult.builder(
                        List.of(
                                new McpSchema.PromptMessage(
                                        McpSchema.Role.ASSISTANT,
                                        McpSchema.TextContent.builder(message).build()
                                )
                        )
                )
                .description("Code explanation prompt")
                .build();
    }
}