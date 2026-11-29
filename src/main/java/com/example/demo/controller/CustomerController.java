package com.example.demo.controller;


import com.example.demo.model.Customer;
import com.example.demo.model.dto.CustomerRequest;
import com.example.demo.model.dto.CustomerResponse;
import com.example.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class CustomerController {

    @Autowired
    CustomerService customerService;



    @GetMapping("/allcustomers")
    public List<Customer> findAll() {
        return customerService.findAllCustomers();
    }

//    @PostMapping( "/createcustomer")
//    public void createCustomer(@RequestBody Customer customer) {
//
//        if(customer.getStatus() == null) {
//            customer.setStatus("ACTIVE");
//        }
//        customerService.createCustomerServ(customer);
//    }



    @PostMapping("/createcustomer")
    public void createCustomer(
            @RequestBody CustomerRequest request) {

        customerService.createCustomerServ(
                request
        );

    }

    @PostMapping( "/modifycustomer")
    public void modifyCustomer(@RequestBody Customer cust) {
        customerService.modifyCustomerServ(cust);

    }



//    @GetMapping("/getcustomer")
//    public Customer findcustomerById(@RequestBody Customer customer) {
//        return customerService.findACustomers(customer.getCust_id());
//    }

    @GetMapping("/customer/{id}")
    public CustomerResponse findCustomerById(
            @PathVariable int id) {

        return customerService.findACustomers(id);
    }



    @GetMapping("/getactivecustomer")
    public List<Customer> findcustomerByStatus() {
        return customerService.findByStatus("ACTIVE");
    }

    @PostMapping("/removecustomer")
    public void removeCustomer(
            @RequestBody Customer customer){

        customerService.removeCustomer(
                customer.getCust_id());

    }



}
