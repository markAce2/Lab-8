package com.Labitag.Lab7.controller;

import com.Labitag.Lab7.Product;
import com.Labitag.Lab7.ProductService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductGraphQLController {

    private final ProductService productService;

    public ProductGraphQLController(ProductService productService) {
        this.productService = productService;
    }

    @QueryMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @QueryMapping
    public Product getProductById(@Argument long id) {
        Optional<Product> product = productService.getProductById(id);
        return product.orElse(null);
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        Product product = new Product();
        product.setName(input.name());
        product.setPrice(input.price());
        return productService.createProduct(product);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument UpdateProductInput input) {
        Product productDetails = new Product();
        productDetails.setName(input.name());
        productDetails.setPrice(input.price());
        
        Optional<Product> updatedProduct = productService.updateProduct(id, productDetails);
        return updatedProduct.orElse(null);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        return productService.deleteProduct(id);
    }

    // Record classes for GraphQL Input types
    public record ProductInput(String name, Double price) {}
    
    public record UpdateProductInput(String name, Double price) {}
}