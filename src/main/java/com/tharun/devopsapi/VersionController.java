package com.tharun.devopsapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class VersionController {

    @GetMapping("/api/version")
    public Map<String, String> version() {
        String v = System.getenv().getOrDefault("APP_VERSION", "1.0");
        return Map.of("app", "devops-api", "version", v);
    }
}
