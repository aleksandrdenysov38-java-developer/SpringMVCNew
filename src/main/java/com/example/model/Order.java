package com.example.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private LocalDate creationDate;
    private double totalCost;
    private List<Product> products;

    public Order(Long id, List<Product> products) {
        this.id = id;
        this.creationDate = LocalDate.now();
        this.products = products;
        this.totalCost = products.stream()
                .mapToDouble(Product::getCost)
                .sum();
    }
}
