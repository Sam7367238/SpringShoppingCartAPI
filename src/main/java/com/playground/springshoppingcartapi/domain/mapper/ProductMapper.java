package com.playground.springshoppingcartapi.domain.mapper;

import com.playground.springshoppingcartapi.domain.entity.Product;
import com.playground.springshoppingcartapi.domain.request.CreateProductRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(CreateProductRequest request);
}
