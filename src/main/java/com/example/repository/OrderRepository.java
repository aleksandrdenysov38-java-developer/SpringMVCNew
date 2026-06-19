package com.example.repository;

import com.example.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepository {
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();


    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }


    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }


    public Order save(Order order) {
        orders.put(order.getId(), order);
        return order;
    }
}
