package com.springBootApplication.Java_SpringBoot_Project.Repository;

import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {


    Optional<Customer> findByCustomername(String name);
}
