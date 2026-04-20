package com.springBootApplication.Java_SpringBoot_Project.Repository;

import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {


}
