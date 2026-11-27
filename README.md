# Orbix MCP Server

**Orbix** is an Integration and Orchestration Platform that exposes its capabilities to AI applications through the [Model Context Protocol (MCP)](https://modelcontextprotocol.io/).

Built as a Spring Boot application using the Spring AI MCP server starter (WebMVC, Streamable HTTP transport), it provides AI clients with **tools**, **prompts**, and **resources** implemented with simple annotations.

## Tech Stack

| Component      | Technology                          |
| -------------- | ----------------------------------- |
| Language       | Java 25                             |
| Framework      | Spring Boot 4.0.x                   |
| AI / MCP       | Spring AI 2.0.x (MCP Server starter) |
| Transport      | Streamable HTTP (sync)              |
| Build          | Maven (with Maven wrapper)          |
| Monitoring     | Spring Boot Actuator                |

## Exposed MCP Capabilities

### Tools

| Name              | Description                                     | Parameters            |
| ----------------- | ----------------------------------------------- | --------------------- |
| `greet_user`      | Greets a user by their name                     | `name` (string, req.) |
| `get_current_time`| Returns the current date and time in Sao Paulo  | —                     |

### Prompts

| Name           | Description                                              | Parameters            |
| -------------- | -------------------------------------------------------- | --------------------- |
| `code_review`  | Reviews source code and identifies potential improvements | `code` (string, req.) |
| `explain_code` | Explains source code in a clear and structured way       | `code` (string, req.) |

### Resources

| URI                             | Name               | Description                                       |
| ------------------------------- | ------------------ | ------------------------------------------------- |
| `orbix://about`                 | Orbix Information  | General information about the Orbix platform      |
| `orbix://capabilities/{category}` | Orbix Capabilities | Information about a capability (`tools`, `resources`, `prompts`) |

## Project Structure

```
orbix-mcp-server
├── src
│   ├── main
│   │   ├── java/com/well/tech/mcp
│   │   │   ├── OrbixMcpServerApplication.java   # Application entry point
│   │   │   ├── config/McpConfiguration.java     # MCP-related configuration
│   │   │   ├── prompts/GeneralPrompts.java      # @McpPrompt definitions
│   │   │   ├── resources/GeneralResources.java  # @McpResource definitions
│   │   │   └── tools/GeneralTools.java          # @McpTool definitions
│   │   └── resources/application.yaml           # App & MCP server configuration
│   └── test
│       └── java/com/well/tech/mcp               # Unit tests (tools, prompts, resources)
├── pom.xml
├── mvnw / mvnw.cmd                              # Maven wrapper
└── HELP.md                                      # Spring Initializr reference docs
```

## Requirements

- **Java 25** (JDK)
- **Maven** (or use the bundled wrapper: `./mvnw` / `mvnw.cmd`)

## Getting Started

### Run

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

### Test

```bash
./mvnw test
```

### Build

```bash
./mvnw package
```

## Endpoints

The server runs on **port 8000** by default (see `src/main/resources/application.yaml`).

| Endpoint                  | Description                          |
| ------------------------- | ------------------------------------ |
| `http://localhost:8000/mcp` | MCP Streamable HTTP endpoint        |
| `http://localhost:8000/actuator/health` | Health check                |

## Configuration

The MCP server is configured in `src/main/resources/application.yaml`:

```yaml
server:
  port: 8000

spring:
  application:
    name: orbix-mcp-server
  ai:
    mcp:
      server:
        name: orbix
        version: 0.0.1
        protocol: STREAMABLE   # Streamable HTTP transport
        type: SYNC             # Synchronous (blocking) operations
        annotation-scanner:
          enabled: true        # Scan @McpTool, @McpPrompt, @McpResource
```

## Connecting an MCP Client

Example `mcpServers` configuration for a Streamable HTTP client (e.g. Claude Desktop, OpenCode):

```json
{
  "mcpServers": {
    "orbix": {
      "url": "http://localhost:8000/mcp"
    }
  }
}
```

## Adding Your Own Capabilities

Capabilities are defined with Spring AI annotations — no manual registration needed:

```java
@Component
public class ExampleTools {

    @McpTool(name = "my_tool", description = "Does something useful")
    public String doSomething(
            @McpToolParam(description = "Input value", required = true) String value
    ) {
        // ...
        return "Done";
    }
}
```

- **Tools** — `@McpTool` + `@McpToolParam` for callable operations.
- **Prompts** — `@McpPrompt` + `@McpArg`, returning an `McpSchema.GetPromptResult`.
- **Resources** — `@McpResource` with a `uri` (supports path templates such as `{category}`).

## License

TBD