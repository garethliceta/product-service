package com.tienda.product.domain.port.output;

import com.tienda.product.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {
    
    Product save(Product product);
    
    Optional<Product> findById(String id);
    
    List<Product> findAll();
    
    List<Product> findByCategory(String category);
    
    void deleteById(String id);
    
    List<Product> searchByNameOrDescription(String searchTerm);
}