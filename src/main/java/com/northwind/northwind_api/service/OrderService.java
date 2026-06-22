package com.northwind.northwind_api.service;

import com.northwind.northwind_api.model.Customer;
import com.northwind.northwind_api.model.Order;
import com.northwind.northwind_api.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // ----------READ----------
    public List<Order> getAllOrders(){
        return orderRepository.findAllWithCustomer();
    }

    public Order getOrderById(int id){
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public List<Order> getOrdersByCustomerId(String id){
        return orderRepository.findByCustomer_CustomerIdContainsIgnoreCase(id);
    }

    public List<Order> getOrdersByEmployeeId(int id){
        return orderRepository.findByEmployeeId(id);
    }

    // ----------CREATE----------
    public Order createOrder(Order order){
        return orderRepository.save(order);
    }

    // ----------UPDATE----------
    public Order updateOrder(int id, Order updatedOrder){
        Order existing = getOrderById(id);
        existing.setShipCountry(updatedOrder.getShipCountry());
        existing.setShipName(updatedOrder.getShipName());
        
        return orderRepository.save(existing);
    }

    // ----------DELETE----------
    public void deleteOrder(int id){
        orderRepository.deleteById(id);
    }
    

}
