package com.northwind.northwind_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderId")
    private int orderId;

  //  @Column(name = "CustomerId")
 //   private String customerId; // foreign key = unupdatable

    @Column(name = "EmployeeId")
    private int employeeId; //foreign kew = unupdatable

    @Column(name = "ShipCountry")
    private String shipCountry;

    @Column(name = "ShipName")
    private String shipName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CustomerId")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // <--  this tells Json to skip over Hibernate's internal system details.
    private Customer customer;

    // ==========Get/Set===============================
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

//    public String getCustomer() {
//        return customerId;
//    }
//
//    public void setCustomer(String customerId) {
//        this.customerId = customerId;
//    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getShipCountry() {
        return shipCountry;
    }

    public void setShipCountry(String shipCountry) {
        this.shipCountry = shipCountry;
    }

    public String getShipName() {
        return shipName;
    }

    public void setShipName(String shipName) {
        this.shipName = shipName;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
