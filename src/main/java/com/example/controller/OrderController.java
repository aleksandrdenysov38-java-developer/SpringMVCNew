package com.example.controller;

import com.example.model.Order;
import com.example.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/{id}")

    public ResponseEntity<Order> getOrderById(@PathVariable("id") Long id) {
        return orderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }


    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {

        Order newOrder = new Order(order.getId(), order.getProducts());
        Order savedOrder = orderRepository.save(newOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }
}
