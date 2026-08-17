package com.tienda.product.application.service;

import com.tienda.product.application.dto.ProductDTO;
import com.tienda.product.application.mapper.ProductMapper;
import com.tienda.product.domain.model.Product;
import com.tienda.product.domain.port.input.ProductServicePort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ProductApplicationService {

    private final ProductServicePort productServicePort;
    private final ProductMapper productMapper;

    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = productMapper.toDomain(productDTO);
        Product savedProduct = productServicePort.createProduct(product);
        return productMapper.toDTO(savedProduct);
    }

    public Optional<ProductDTO> getProductById(String id) {
        return productServicePort.getProductById(id)
                .map(productMapper::toDTO);
    }

    public List<ProductDTO> getAllProducts() {
        return productServicePort.getAllProducts().stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategory(String category) {
        return productServicePort.getProductsByCategory(category).stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO updateProduct(String id, ProductDTO productDTO) {
        Product product = productMapper.toDomain(productDTO);
        Product updatedProduct = productServicePort.updateProduct(id, product);
        return productMapper.toDTO(updatedProduct);
    }

    public void deleteProduct(String id) {
        productServicePort.deleteProduct(id);
    }

    public List<ProductDTO> searchProducts(String searchTerm) {
        return productServicePort.searchProducts(searchTerm).stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }
}