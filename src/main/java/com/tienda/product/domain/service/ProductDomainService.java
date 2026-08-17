package com.tienda.product.domain.service;

import com.tienda.product.domain.model.Product;
import com.tienda.product.domain.port.input.ProductServicePort;
import com.tienda.product.domain.port.output.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ProductDomainService implements ProductServicePort {

    private final ProductRepositoryPort productRepositoryPort;

    @Override
    public Product createProduct(Product product) {
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        product.setActive(true);
        return productRepositoryPort.save(product);
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return productRepositoryPort.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepositoryPort.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepositoryPort.findByCategory(category);
    }

    @Override
    public Product updateProduct(String id, Product product) {
        product.setId(id);
        product.setUpdatedAt(LocalDateTime.now());
        return productRepositoryPort.save(product);
    }

    @Override
    public void deleteProduct(String id) {
        productRepositoryPort.deleteById(id);
    }

    @Override
    public List<Product> searchProducts(String searchTerm) {
        return productRepositoryPort.searchByNameOrDescription(searchTerm);
    }
}