package com.tienda.product.application.mapper;

import com.tienda.product.application.dto.ProductDTO;
import com.tienda.product.domain.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(
    componentModel = "spring",
    nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS
)
public interface ProductMapper {

    ProductDTO toDTO(Product product);
    
    Product toDomain(ProductDTO productDTO);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Product toDomainForCreate(ProductDTO productDTO);
}