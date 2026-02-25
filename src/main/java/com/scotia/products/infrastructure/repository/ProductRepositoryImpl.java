package com.scotia.products.infrastructure.repository;

import com.scotia.products.domain.model.Product;
import com.scotia.products.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductR2dbcRepository repository;

    public ProductRepositoryImpl(ProductR2dbcRepository repository) {
        this.repository = repository;
    }

    private ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setCode(p.getCode());
        e.setName(p.getName());
        e.setDescription(p.getDescription());
        e.setPrice(p.getPrice());
        e.setCategory(p.getCategory());
        e.setRegDate(p.getRegDate());
        e.setModDate(p.getModDate());
        e.setState(p.getState());
        return e;
    }

    private Product toDomain(ProductEntity e) {
        Product p = new Product();
        p.setId(e.getId());
        p.setCode(e.getCode());
        p.setName(e.getName());
        p.setDescription(e.getDescription());
        p.setPrice(e.getPrice());
        p.setCategory(e.getCategory());
        p.setRegDate(e.getRegDate());
        p.setModDate(e.getModDate());
        p.setState(e.getState());
        return p;
    }

    @Override
    public Mono<Product> save(Product product) {
        return repository.save(toEntity(product)).map(this::toDomain);
    }

    @Override
    public Mono<Product> findById(Integer id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Flux<Product> findAll() {
        return repository.findAll().map(this::toDomain);
    }

    @Override
    public Mono<Product> update(Integer id, Product product) {
        return repository.findById(id)
                .flatMap(e -> {
                    product.setId(id);
                    return repository.save(toEntity(product));
                })
                .map(this::toDomain);
    }

    @Override
    public Mono<Void> delete(Integer id) {
        return repository.deleteById(id);
    }
}
