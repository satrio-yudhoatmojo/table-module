package com.example.table_module.model;

public class Product {
    private String id;
    private String name;
    private double price;
    
    // Constructor
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter methods
    public String getId() {
        return id;
    } 

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    // Setter methods
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
