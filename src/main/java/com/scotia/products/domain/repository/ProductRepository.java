package com.scotia.products.domain.repository;

import com.scotia.products.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepository {

    Mono<Product> save(Product product);

    Mono<Product> findById(Integer id);

    Flux<Product> findAll();

    Mono<Product> update(Integer id, Product product);

    Mono<Void> delete(Integer id);
}
