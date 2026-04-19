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
        if(order.getQuantity() < 0) {  // dependiendo del negocio validacion de canitidades igual a 0
            return null; // no se puede retornar un null en caso de error
            // la correcion -> seria throw new RuntimeException("Quantity cannot be negative");
            // o mejor aun -> throw new IllegalArgumentException("Quantity cannot be negative");
        }
        return repository.save(order);
    }

    public Order getOrderById(Long id) { 
        return repository.findById(id).get();
        // se esta usando el get sin validar el opcional, 
        // la version coprregida seria -> Order existing = repository.findById(id)
        //.orElseThrow(() -> new RuntimeException("Order not found"));
        // esto tambien aplica en la actualizacion de ordenes, validar si la orden existe antes de actualizar
        // y en getOrdersByStatus validar si el status es valido antes de consultar por ordenes con ese status
    }

    public List<Order> getOrdersByStatus(String status) {
        return repository.findByStatus(status);
    }

    /*
    aqui existe un mal manejo de excepcion pero no rompe el codigo
    la version mejorada seria asi manejando la excepcion 
    
    try {
    repository.deleteById(id);
} catch (Exception e) {
    throw new RuntimeException("Order not found");
}
    */
    public String deleteOrder(Long id) {
        repository.deleteById(id);
        return "deleted";
    }

 
    public Order updateOrder(Long id, Order newOrder) {
        Order existing = repository.findById(id).get();  // validar si la orden existe antes de actualizar
        
        existing.setProduct(newOrder.getProduct());
        existing.setQuantity(newOrder.getQuantity());
        existing.setPrice(newOrder.getPrice());
        existing.setStatus(newOrder.getStatus());

        return repository.save(existing);
    }
}

/*
para el ultimo metodo estamos actualizando todo aunque venga null, podriamos validar cada caso de esta forma

if (newOrder.getProduct() != null) {
    existing.setProduct(newOrder.getProduct());
}

if (newOrder.getQuantity() != 0) {   tener cuidado con esto ya que puede ser un valor valido el 0
    existing.setQuantity(newOrder.getQuantity());
}

if (newOrder.getPrice() != 0) {
    existing.setPrice(newOrder.getPrice());
}

if (newOrder.getStatus() != null) {
    existing.setStatus(newOrder.getStatus());
}

esto ayudandote de los wrappers para validar correctamente los nulls
*/