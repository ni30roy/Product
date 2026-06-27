package com.ecommerce.product.service;

import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository repository;

    public Product create(Product product) {
        System.out.println("ser");
        product.setCreatedAt(LocalDateTime.now());
        System.out.println("saved");

        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product update(UUID id, Product updated) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        product.setName(updated.getName());
        product.setDescription(updated.getDescription());
        product.setPrice(updated.getPrice());
        product.setCategory(updated.getCategory());
        product.setStock(updated.getStock());
        product.setUpdatedAt(LocalDateTime.now());

        return repository.save(product);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public List<Product> search(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword);
    }
}