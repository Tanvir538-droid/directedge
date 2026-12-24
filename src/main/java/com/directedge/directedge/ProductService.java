package com.directedge.directedge;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product add(Product product) {
        return repository.save(product);
    }

    public Product update(Long id, Product product) {
        findOrThrow(id);
        product.setId(id);
        return repository.save(product);
    }

    public void delete(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    public Product addStock(Long id, int amount) {
        Product product = findOrThrow(id);
        product.setQuantity(product.getQuantity() + amount);
        return repository.save(product);

    }

    private Product findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
