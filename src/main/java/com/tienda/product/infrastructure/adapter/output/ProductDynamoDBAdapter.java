package com.tienda.product.infrastructure.adapter.output;

import com.tienda.product.domain.model.Product;
import com.tienda.product.domain.port.output.ProductRepositoryPort;
import com.tienda.product.infrastructure.repository.ProductDynamoDBEntity;
import com.tienda.product.infrastructure.repository.ProductDynamoDBMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.ScanEnhancedRequest;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductDynamoDBAdapter implements ProductRepositoryPort {

    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;
    private final ProductDynamoDBMapper productDynamoDBMapper;

    @Override
    public Product save(Product product) {
        ProductDynamoDBEntity entity = productDynamoDBMapper.toEntity(product);
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        productTable.putItem(entity);
        return productDynamoDBMapper.toDomain(entity);
    }

    @Override
    public Optional<Product> findById(String id) {
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        Key key = Key.builder().partitionValue(id).build();
        ProductDynamoDBEntity entity = productTable.getItem(key);
        return Optional.ofNullable(entity)
                .map(productDynamoDBMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        return productTable.scan().items().stream()
                .map(productDynamoDBMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByCategory(String category) {
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        List<ProductDynamoDBEntity> allProducts = productTable.scan().items();
        return allProducts.stream()
                .filter(entity -> category.equals(entity.getCategory()))
                .map(productDynamoDBMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        Key key = Key.builder().partitionValue(id).build();
        productTable.deleteItem(key);
    }

    @Override
    public List<Product> searchByNameOrDescription(String searchTerm) {
        DynamoDbTable<ProductDynamoDBEntity> productTable = getTable();
        List<ProductDynamoDBEntity> allProducts = productTable.scan().items();
        String lowerSearchTerm = searchTerm.toLowerCase();
        return allProducts.stream()
                .filter(entity -> 
                    (entity.getName() != null && entity.getName().toLowerCase().contains(lowerSearchTerm)) ||
                    (entity.getDescription() != null && entity.getDescription().toLowerCase().contains(lowerSearchTerm))
                )
                .map(productDynamoDBMapper::toDomain)
                .collect(Collectors.toList());
    }

    private DynamoDbTable<ProductDynamoDBEntity> getTable() {
        return dynamoDbEnhancedClient.table("products", 
                TableSchema.fromBean(ProductDynamoDBEntity.class));
    }
}