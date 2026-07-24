package com.example.ProductManagementSystem;

import com.example.ProductManagementSystem.DTOs.ProductResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO mapProductToProductResponse(Product product);
    //DTO                                         //Entity
}
