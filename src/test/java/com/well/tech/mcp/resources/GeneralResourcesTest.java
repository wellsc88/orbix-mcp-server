package com.well.tech.mcp.resources;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneralResourcesTest {

    private final GeneralResources resources =
            new GeneralResources();

    @Test
    void shouldReturnOrbixInformation() {
        String result = resources.getAbout();

        assertTrue(result.contains("Orbix"));
        assertTrue(result.contains("Integration"));
    }

    @Test
    void shouldReturnToolsCapability() {
        String result = resources.getCapabilities("tools");

        assertTrue(result.contains("execute operations"));
    }

    @Test
    void shouldHandleUnknownCapability() {
        String result = resources.getCapabilities("unknown");

        assertTrue(result.contains("No information available"));
    }
}
