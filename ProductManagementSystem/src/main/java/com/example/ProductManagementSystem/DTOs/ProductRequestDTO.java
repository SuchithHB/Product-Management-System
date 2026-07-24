package com.example.ProductManagementSystem.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {


            @NotBlank
            String name;

            @NotBlank
            String description;

            @Positive
            Double price;

            @PositiveOrZero
            int quantity;

            @NotBlank
            String category;

   }

