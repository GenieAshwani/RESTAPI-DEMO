package com.demo.restapi.repository;

import com.demo.restapi.model.Product;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryProductRepository {
    
    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(0);
    
    // Initialize with sample data
    public InMemoryProductRepository() {
        // Sample data initialization
        saveInitialProduct(new Product("Laptop", "High performance laptop with 16GB RAM", 1299.99, 10));
        saveInitialProduct(new Product("Smartphone", "Latest model with dual camera", 799.99, 25));
        saveInitialProduct(new Product("Tablet", "10-inch screen with 64GB storage", 349.99, 15));
        saveInitialProduct(new Product("Headphones", "Noise-cancelling wireless headphones", 199.99, 30));
        saveInitialProduct(new Product("Monitor", "27-inch 4K LED monitor", 299.99, 8));
    }
    
    private void saveInitialProduct(Product product) {
        Long id = idCounter.incrementAndGet();
        product.setId(id);
        products.put(id, product);
    }
    
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }
    
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }
    
    public Product save(Product product) {
        if (product.getId() == null) {
            // New product
            Long newId = idCounter.incrementAndGet();
            product.setId(newId);
        }
        products.put(product.getId(), product);
        return product;
    }
    
    public boolean existsById(Long id) {
        return products.containsKey(id);
    }
    
    public void deleteById(Long id) {
        products.remove(id);
    }
}
