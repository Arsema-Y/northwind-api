package com.northwind.northwind_api.service;

import com.northwind.northwind_api.CustomeException.ResourceNotFoundException;
import com.northwind.northwind_api.model.Customer;
import com.northwind.northwind_api.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    
    private final CustomerRepository customerRepository;


    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    //-----------READ ------------
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public List<Customer> getCustomerById(String id){
        List<Customer> customers = customerRepository.findByCustomerIdContainsIgnoreCase(id);

        if (customers.isEmpty()) {
            throw new ResourceNotFoundException("No customers found matching ID: " + id);
        }

        return customers;
    }

    public List<Customer> getCustomerByName(String name){
        return customerRepository.findByContactNameContainsIgnoreCase(name);
    }


    //-----------CREATE ------------
    public Customer createcustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    //-----------UPDATE ------------
    public Customer updateCustomer(String id, Customer updatedcustomer) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("customer not found with id: " + id));
        existing.setContactName(updatedcustomer.getContactName());
        existing.setContactTitle(updatedcustomer.getContactTitle());

        return customerRepository.save(existing);

    }

    //-----------DELETE ------------
    public void deleteCustomer(String id) {
        customerRepository.deleteById(id);

    }

}
