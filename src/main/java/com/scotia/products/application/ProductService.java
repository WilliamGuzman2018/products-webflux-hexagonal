package com.scotia.products.application;

import com.scotia.products.domain.model.Product;
import com.scotia.products.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Mono<Product> create(Product product) {
        return repository.save(product);
    }

    public Mono<Product> getById(Integer id) {
        return repository.findById(id);
    }

    public Flux<Product> getAll() {
        return repository.findAll();
    }

    public Mono<Product> update(Integer id, Product product) {
        return repository.update(id, product);
    }

    public Mono<Void> delete(Integer id) {
        return repository.delete(id);
    }
}
