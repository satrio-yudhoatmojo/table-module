package com.example.table_module.tablemodule;

import com.example.table_module.model.Product;
import com.example.table_module.repository.ProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProductTableModule {

    private final ProductRepository productRepository;

    public ProductTableModule(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // A method to create a new product.
    public Product createNewProduct(String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero.");
        }
        Product newProduct = new Product(UUID.randomUUID().toString(), name, price);
        return productRepository.save(newProduct);
    }

    // A method to change the price of a product.
    public Product changePrice(String productId, double newPrice) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isEmpty()) {
            throw new IllegalArgumentException("Product not found with ID: " + productId);
        }

        Product product = optionalProduct.get();
        if (newPrice <= 0) {
            throw new IllegalArgumentException("New price must be greater than zero.");
        }

        // The logic is in the module, not the product object.
        product.setPrice(newPrice); 
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
