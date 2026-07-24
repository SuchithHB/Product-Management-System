package com.example.ProductManagementSystem;

import com.example.ProductManagementSystem.DTOs.ProductRequestDTO;
import com.example.ProductManagementSystem.DTOs.ProductResponseDTO;
import com.example.ProductManagementSystem.Exception.ProductNotFoundException;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceClass {
    @Autowired
    private ProductRepository repo;

    private ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);

    public ProductResponseDTO addProduct(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        Product savedProduct = repo.save(product);
        return new ProductResponseDTO(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                savedProduct.getPrice(),
                savedProduct.getQuantity(),
                savedProduct.getCategory()
        );
    }

    public List<ProductResponseDTO> addManyProducts(List<ProductRequestDTO> dtos) {
        ArrayList<Product> products = new ArrayList<>();
        for (ProductRequestDTO dto: dtos){
            Product prodct  = new Product();
            prodct.setName(dto.getName());
            prodct.setCategory(dto.getCategory());
            prodct.setDescription(dto.getDescription());
            prodct.setPrice(dto.getPrice());
            prodct.setQuantity(dto.getQuantity());
            products.add(prodct);
        }
        List<Product> savedProducts = repo.saveAll(products);
        List<ProductResponseDTO> productResponseDTOS = new ArrayList<>();
        for(Product product: savedProducts){
            ProductResponseDTO productResponseDTO = new ProductResponseDTO(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getQuantity(),
                    product.getCategory());
           productResponseDTOS.add(productResponseDTO);
        }
        return productResponseDTOS;


    }

    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products =  repo.findAll();
        List<ProductResponseDTO> productResponseDTOS = new ArrayList<>();
        for(Product product: products){
            ProductResponseDTO productResponseDTO = new ProductResponseDTO(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getQuantity(),
                    product.getCategory());
            productResponseDTOS.add(productResponseDTO);
        }
        return productResponseDTOS;
    }

    public ProductResponseDTO getProductById(int id) {
        Product product = repo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        ProductResponseDTO productResponseDTO = new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory()
        );
        return productResponseDTO;
    }




//earlier ---        return repo.findById(id).orElseThrow(()-> new ProductNotFoundException("Product with ID " + id + " not found"));// HERE findById actually returns in Optional so we use Optional<Product>


    public ProductResponseDTO updateProduct(int id, ProductRequestDTO dto) {

        Product updatedProduct = repo.findById(id).orElseThrow(()->new ProductNotFoundException("Product with ID " + id + " not found"));

            updatedProduct.setName(dto.getName());
            updatedProduct.setDescription(dto.getDescription());
            updatedProduct.setPrice(dto.getPrice());
            updatedProduct.setQuantity(dto.getQuantity());
            updatedProduct.setCategory(dto.getCategory());

        Product savedProduct = repo.save(updatedProduct);
        return new ProductResponseDTO(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                savedProduct.getPrice(),
                savedProduct.getQuantity(),
                savedProduct.getCategory());
    }

    public void deleteProductById(int id) {
       Product product = repo.findById(id).orElseThrow(()->new ProductNotFoundException("Product with ID " + id + " not found"));
        repo.delete(product);
    }
}
