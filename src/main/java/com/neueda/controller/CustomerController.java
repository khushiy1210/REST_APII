package com.neueda.controller;


import com.neueda.entity.Customer;
import com.neueda.service.Customerservice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    private final Customerservice service;

    public CustomerController(Customerservice service) {
        this.service = service;
    }

    @PostMapping
    public String addCustomer(@RequestBody Customer c){

        service.addCustomer(c);
        return "Customer added successfully";
    }
}
