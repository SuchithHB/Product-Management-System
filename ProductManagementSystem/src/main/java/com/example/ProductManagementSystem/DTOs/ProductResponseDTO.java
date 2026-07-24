package com.example.ProductManagementSystem.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {

        Long id;
        String name;
        String description;
        double price;
        int quantity;
        String category;

}