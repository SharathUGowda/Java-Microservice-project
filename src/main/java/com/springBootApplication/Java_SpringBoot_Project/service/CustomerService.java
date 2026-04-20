package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.Exception.CustomerNotFoundException;
import com.springBootApplication.Java_SpringBoot_Project.Repository.CustomerRepository;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;

import java.util.List;

@Service
@Slf4j
public class CustomerService {


    private final CustomerRepository customerRepository;

//    private static final Logger logger= LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

//    @Transactional(progration = Progration.REQUIRED, isolation = Isolation.READ_COMMITTED)
    public Customer addCustomer(Customer customer) {
        log.info("Added into DB");
        log.error("Adding in DB");
        log.warn("Adding in a DB");

        boolean validate =validateCustomername(customer.getName());
        if(validate) {
            return customerRepository.save(customer);
        }else {
            throw new RuntimeException("Invalid Name of Product");
        }
    }

    public Customer getCustomer(int customerId) {
        return customerRepository.findById(customerId).orElse(null);
    }

    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    public Customer updateCustomer(Customer customer, int CustomerId) {

        Customer coun=customerRepository.findById(CustomerId).orElseThrow(() ->  new CustomerNotFoundException("Customer Not found id:"+ CustomerId));

        coun.setName(customer.getName());
        coun.setEmail(customer.getEmail());

        return customerRepository.save(coun);
    }

    private boolean validateCustomername(String name){
        return  name !=null && !name.isEmpty();
    }
}
