package com.tharun.devopsapi;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VersionControllerTest {

    @Test
    void versionReturnsAppName() {
        Map<String, String> result = new VersionController().version();
        assertEquals("devops-api", result.get("app"));
    }
}
