package com.fadel.demo.mapper;

import com.fadel.demo.dto.ProductRequest;
import com.fadel.demo.dto.ProductResponse;
import com.fadel.demo.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toResponse(Product product);
    Product toEntity(ProductRequest request);
    void updateEntity(@MappingTarget Product product, ProductRequest request);
}
