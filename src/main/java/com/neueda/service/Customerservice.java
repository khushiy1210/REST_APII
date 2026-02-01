package com.neueda.service;


import com.neueda.entity.Customer;
import com.neueda.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class Customerservice {
    private final CustomerRepository repository;


    public Customerservice(CustomerRepository repo) {
        this.repository = repo;
    }

    public void addCustomer(Customer c){
        repository.addCustomer(c);
    }
}
