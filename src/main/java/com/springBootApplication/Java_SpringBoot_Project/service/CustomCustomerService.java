package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.Exception.CustomerNotFoundException;
import com.springBootApplication.Java_SpringBoot_Project.Repository.CustomerRepository;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class CustomCustomerService implements UserDeatilService {

    @Override
    public UserDetails loadCustomerByCustName(String username) throws CustomerNotFoundException {
        // Fetch user from DB (replace with repository call)
        if ("admin".equals(username)) {
            return (UserDetails) org.springframework.security.core.userdetails.User
                    .withUsername("admin")
                    .password("$2a$10$7Qk...") // BCrypt encoded password
                    .roles("ADMIN")
                    .build();
        }
        throw new CustomerNotFoundException("User not found: " + username);
    }




}
