package com.example.table_module.controller;

import java.util.List;

import com.example.table_module.model.Product;
import com.example.table_module.tablemodule.ProductTableModule;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class ProductController {

    private final ProductTableModule productTableModule;

    public ProductController(ProductTableModule productTableModule) {
        this.productTableModule = productTableModule;
    }

    @PostMapping("/create")
    public Product createProduct(@RequestParam String name, @RequestParam double price) {
        return productTableModule.createNewProduct(name, price);
    }

    @PutMapping("/{id}/price")
    public Product changePrice(@PathVariable String id, @RequestParam double newPrice) {
        return productTableModule.changePrice(id, newPrice);
    }

    @GetMapping("/products")
    public List<Product> listAllProducts() {
        return productService.getAllProducts();
    }
}
