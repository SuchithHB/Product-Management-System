package com.example.ProductManagementSystem;

import com.example.ProductManagementSystem.DTOs.ProductRequestDTO;
import com.example.ProductManagementSystem.DTOs.ProductResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ShopKart")
public class ControllerClass {
    @Autowired
    private ServiceClass service;
    //	Add Product
    @PostMapping("/addProduct")
    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductRequestDTO dto) {
        return new ResponseEntity<>(service.addProduct(dto), HttpStatus.CREATED);
    }
    @PostMapping("/addManyProducts")
    public ResponseEntity<List<ProductResponseDTO>> addManyProducts(@RequestBody List<@Valid ProductRequestDTO> dtos) {
        return new ResponseEntity<>(service.addManyProducts(dtos), HttpStatus.CREATED);
    }
    @GetMapping("/GetAllProducts")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
    @GetMapping("GetProductsById/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable int id) {
        ProductResponseDTO productResponseDTO = service.getProductById(id);
        return new ResponseEntity<>(productResponseDTO, HttpStatus.OK);
    }
    @PutMapping("/UpdateProduct/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable int id,@Valid @RequestBody ProductRequestDTO dto) {
        return new ResponseEntity<>(service.updateProduct(id, dto), HttpStatus.OK);
    }
    @DeleteMapping("DeleteProductById/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable int id) {
         service.deleteProductById(id);
         return ResponseEntity.ok("Product is deleted");
    }

}
