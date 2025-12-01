package com.ubana.Lab_7.controller;

import com.ubana.Lab_7.model.Product;
import com.ubana.Lab_7.service.ProductService;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

// This class will handle all GraphQL operations
@Controller
public class ProductGraphQLController {

    private final ProductService productService;

    public ProductGraphQLController(ProductService productService) {
        this.productService = productService;
    }

    // --- QUERY MAPPINGS (READ OPERATIONS) ---

    @QueryMapping
    public List<Product> allProducts() {
        return productService.findAll();
    }

    @QueryMapping
    public Optional<Product> productById(@Argument Long id) {
        return productService.findById(id);
    }

    // --- MUTATION MAPPINGS (WRITE OPERATIONS) ---

    @MutationMapping
    public Product createProduct(@Argument String name, @Argument Double price) {
        Product newProduct = new Product();
        newProduct.setName(name);
        newProduct.setPrice(price);
        return productService.save(newProduct);
    }

    @MutationMapping
    public Optional<Product> updateProduct(
            @Argument Long id,
            @Argument String name,
            @Argument Double price
    ) {
        Product updatedProduct = new Product();
        updatedProduct.setName(name);
        updatedProduct.setPrice(price);

        return productService.update(id, updatedProduct);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        return productService.deleteById(id);
    }
}

