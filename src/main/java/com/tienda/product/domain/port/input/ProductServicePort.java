package com.tienda.product.domain.port.input;

import com.tienda.product.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductServicePort {
    
    Product createProduct(Product product);
    
    Optional<Product> getProductById(String id);
    
    List<Product> getAllProducts();
    
    List<Product> getProductsByCategory(String category);
    
    Product updateProduct(String id, Product product);
    
    void deleteProduct(String id);
    
    List<Product> searchProducts(String searchTerm);
}