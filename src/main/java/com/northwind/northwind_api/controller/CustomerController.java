package com.northwind.northwind_api.controller;

import com.northwind.northwind_api.model.Customer;
import com.northwind.northwind_api.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // ----------READ----------
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers(@RequestParam(required = false) String customerId,
                                                          @RequestParam(required = false) String contactName) {

        List<Customer> customer;
        if (customerId != null) {
            customer = customerService.getCustomerById(customerId);
        } else if (contactName != null) {
            customer = customerService.getCustomerByName(contactName);
        } else {
            customer = customerService.getAllCustomers();
        }
        return ResponseEntity.ok(customer);
    }

    // ----------Create----------
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer created = customerService.createcustomer(customer);

        return ResponseEntity.ok(created);
    }

    // ----------Update----------
    @PutMapping("/{customerId}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable String customerId,
                                                   @RequestBody Customer customer) {
        Customer updated = customerService.updateCustomer(customerId, customer);

        return ResponseEntity.ok(updated);
    }

    // ----------Delete----------
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String customerId
    ) {
        customerService.deleteCustomer(customerId);

        return ResponseEntity.noContent().build();
    }
}
