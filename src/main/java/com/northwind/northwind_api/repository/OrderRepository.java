package com.northwind.northwind_api.repository;

import com.northwind.northwind_api.model.Customer;
import com.northwind.northwind_api.model.Order;
import com.northwind.northwind_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByCustomerIdContainsIgnoreCase(String customerId);

    List<Order> findByEmployeeId(int employeeId);



}
