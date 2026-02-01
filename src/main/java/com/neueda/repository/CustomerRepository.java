package com.neueda.repository;


import com.neueda.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private List<Customer> customers =new ArrayList<>();

    //create
    public void addCustomer(Customer c){
        customers.add(c);
    }



}
