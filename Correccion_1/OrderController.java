package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @GetMapping
    public List<Order> getAll() {
        return service.getAllOrders();
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return service.saveOrder(order);
    }
    /*tambien aqui es mejor usar el ResponseEntity */

    /*
    para estos casos lo correcto seria manejar los codigos http */
    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    /*
    en este lo correcto seria manejar responseEntity de esta forma
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.deleteOrder(id);
    return ResponseEntity.noContent().build(); // 204
    } 
    ¿Por qué es mejor?
    No devuelves strings raros como "deleted"
    Usas estándar HTTP
    Más profesional y claro

*/
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteOrder(id);
    }

    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @RequestBody Order order) {
        return service.updateOrder(id, order);
    }

    @GetMapping("/status/{status}")
    public List<Order> getByStatus(@PathVariable String status) {
        return service.getOrdersByStatus(status);
    }
}