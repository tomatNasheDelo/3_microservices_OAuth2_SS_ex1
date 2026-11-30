package ru.demo.oauth2.serviceb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ServiceBController {
    @GetMapping("/api/b/data")
    public Map<String, String> data() {
        return Map.of("service", "service-b", "message", "JWT validated; internal data returned");
    }
}
