package com.springBootApplication.Java_SpringBoot_Project.controller;

import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import com.springBootApplication.Java_SpringBoot_Project.service.CustomerService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/addCustomer")
    @Transactional
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer) {
     Customer saveCustomer=customerService.addCustomer(customer);

     return new ResponseEntity<>(saveCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/getCustomer/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable("id") int CustomerId) {
        Customer getCutomer =customerService.getCustomer(CustomerId);
        return new ResponseEntity<>(getCutomer, HttpStatus.OK);
    }

    @GetMapping("/getCustomer")
    public ResponseEntity<List<Customer>> getCustomer() {
        List<Customer> getCutomer2 = customerService.getAllCustomer();
        return new ResponseEntity<>(getCutomer2, HttpStatus.OK);
    }

    @PutMapping("/updateCust/{id}")
    public ResponseEntity<?> updateCustomer(@RequestBody Customer customer, @PathVariable("id") int CustomerId) {
        Customer update=customerService.updateCustomer(customer, CustomerId);
        return new ResponseEntity<>(update, HttpStatus.OK);
    }

    @GetMapping("/page")
    public List<Customer> pageAndSortingCustomer(@RequestParam int page, @RequestParam int size){
       return customerService.getAllPageAndSorting(page, size);
    }
}
