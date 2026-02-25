package com.scotia.products;

import com.scotia.products.application.ProductService;
import com.scotia.products.domain.model.Product;
import com.scotia.products.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

class ProductServiceTest {

    @Test
    void testCreateProduct() {
        ProductRepository repo = Mockito.mock(ProductRepository.class);
        ProductService service = new ProductService(repo);

        Product p = new Product();
        p.setId(1);
        p.setCode("P001");
        p.setName("Laptop");
        p.setPrice(BigDecimal.valueOf(1000));
        p.setCategory("Tech");
        p.setRegDate(LocalDateTime.now());
        p.setState(true);

        Mockito.when(repo.save(p)).thenReturn(Mono.just(p));

        StepVerifier.create(service.create(p))
                .expectNext(p)
                .verifyComplete();
    }
}
