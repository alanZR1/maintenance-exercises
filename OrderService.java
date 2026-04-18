package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order saveOrder(Order order) {
        if(order.getQuantity() < 0) {
            return null;
        }
        return repository.save(order);
    }

    public Order getOrderById(Long id) {
        return repository.findById(id).get();
    }

    public List<Order> getOrdersByStatus(String status) {
        return repository.findByStatus(status);
    }

    public String deleteOrder(Long id) {
        repository.deleteById(id);
        return "deleted";
    }

    public Order updateOrder(Long id, Order newOrder) {
        Order existing = repository.findById(id).get();

        existing.setProduct(newOrder.getProduct());
        existing.setQuantity(newOrder.getQuantity());
        existing.setPrice(newOrder.getPrice());
        existing.setStatus(newOrder.getStatus());

        return repository.save(existing);
    }
}