package com.scotia.products.infrastructure.controller;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class RootController {

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Map<String, String>> root() {
        return Mono.just(Map.of(
                "message", "Microservicio Product API - funcionando. Use /api/products para interactuar."));
    }
}
