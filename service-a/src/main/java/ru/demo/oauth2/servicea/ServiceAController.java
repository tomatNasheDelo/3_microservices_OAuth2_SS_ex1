package ru.demo.oauth2.servicea;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class ServiceAController {
    private final WebClient serviceBWebClient;

    public ServiceAController(WebClient serviceBWebClient) {
        this.serviceBWebClient = serviceBWebClient;
    }

    @GetMapping("/api/a/call-b")
    public String callServiceB() {
        return serviceBWebClient.get()
                .uri("/api/b/data")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
