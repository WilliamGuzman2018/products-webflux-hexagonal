package com.scotia.products.infrastructure.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(controllers = RootController.class)
class RootControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void rootReturnsMessage() {
        webTestClient.get().uri("/")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("application/json")
                .expectBody()
                .jsonPath("$.message").isEqualTo("Microservicio Product API - funcionando. Use /api/products para interactuar.");
    }
}
