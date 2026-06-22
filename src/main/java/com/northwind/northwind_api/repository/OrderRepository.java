package com.northwind.northwind_api.repository;

import com.northwind.northwind_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param; // <-- Make sure this is imported
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByCustomer_CustomerIdContainsIgnoreCase( String customerId);

    List<Order> findByEmployeeId(int employeeId);

    @Query("SELECT o " +
            "FROM Order o " +
            "LEFT JOIN FETCH o.customer")
    List<Order> findAllWithCustomer();



}
