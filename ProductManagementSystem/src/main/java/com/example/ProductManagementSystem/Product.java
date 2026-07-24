package com.example.ProductManagementSystem;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is a required field. Cannot be BLANK")
    private String name;
    @NotBlank(message = "Description is a required field. Cannot be BLANK")
    private String description;
    @Positive(message = "Enter a valid price. Cannot be ZERO")
    private Double price;
    @PositiveOrZero(message = "The quantity cannot be negative")
    private Integer quantity;
    @NotBlank(message="Category is required field for better classification of the product")
    private String category;
}