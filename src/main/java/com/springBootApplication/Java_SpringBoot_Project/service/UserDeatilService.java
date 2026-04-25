package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserDeatilService {

    public UserDetails loadCustomerByCustName(String name);
}
