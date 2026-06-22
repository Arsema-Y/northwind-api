package com.northwind.northwind_api.controller;

import com.northwind.northwind_api.model.Order;
import com.northwind.northwind_api.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    // ----------Read----------
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(@RequestParam(required = false) String customerId,
                                                    @RequestParam(required = false) Integer employeeId){

        List<Order> order;
        if(customerId != null && !customerId.trim().isEmpty()){
            order = orderService.getOrdersByCustomerId(customerId);
        }else if(employeeId != null){
            order = orderService.getOrdersByEmployeeId(employeeId);
        }else{
            order = orderService.getAllOrders();
        }
        
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {

        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    // ----------Create----------
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order){
        Order created = orderService.createOrder(order);
        
        return ResponseEntity.ok(created);
    }

    // ----------Update----------
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable int id,
            @RequestBody Order order) {
        Order updated = orderService.updateOrder(id, order);

        return ResponseEntity.ok(updated);
    }

    // ----------Delete----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}
