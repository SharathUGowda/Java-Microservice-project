package com.springBootApplication.Java_SpringBoot_Project.mapper;

import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerRequestDto;
import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerResponseDto;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CustomerMapper {

    public static CustomerResponseDto custDto(Customer customer) {

        CustomerResponseDto custRepoDto = new CustomerResponseDto();
        custRepoDto.setCustomerId(customer.getCustomerId().toString());
        custRepoDto.setFirstName(customer.getFirstName());
        custRepoDto.setLastName(customer.getLastName());
        custRepoDto.setDateOfBrith(customer.getDateOfBrith().toString());
        custRepoDto.setGender(customer.getGender());
        custRepoDto.setEmail(customer.getEmail());
        custRepoDto.setMobileNumber(customer.getMobileNumber());
        custRepoDto.setAlternateMobile(customer.getAlternateMobile());
        custRepoDto.setAddressLine1(customer.getAddressLine1());
        custRepoDto.setAddressLine2(customer.getAddressLine2());
        custRepoDto.setCity(customer.getCity());
        custRepoDto.setState(customer.getState());
        custRepoDto.setCountry(customer.getCountry());
        custRepoDto.setPinCode(customer.getPincode());
        custRepoDto.setAadharNumber(customer.getAadharNumber());
        custRepoDto.setPanNumber(customer.getPanNumber());
        custRepoDto.setCustomerType(customer.getCustomerType());
        custRepoDto.setStatus(customer.getStatus());
        custRepoDto.setRegistrationDate(customer.getRegistrationDate().toString());
        custRepoDto.setUpdatedAt(customer.getUpdatedAt().toString());

        return custRepoDto;


    }

    public static Customer toModel(CustomerRequestDto customerRequestDto){
        Customer customer=new Customer();
        customer.setFirstName(customerRequestDto.getFirstName());
        customer.setLastName(customerRequestDto.getLastName());
        customer.setDateOfBrith(LocalDate.parse(customerRequestDto.getDateOfBirth()));
        customer.setGender(customerRequestDto.getGender());
        customer.setEmail(customerRequestDto.getEmail());
        customer.setMobileNumber(customerRequestDto.getMobileNumber());
        customer.setAlternateMobile(customerRequestDto.getAlternateMobile());
        customer.setAddressLine1(customerRequestDto.getAddressLine1());
        customer.setAddressLine2(customerRequestDto.getAddressLine2());
        customer.setCity(customerRequestDto.getCity());
        customer.setState(customerRequestDto.getState());
        customer.setCountry(customerRequestDto.getCountry());
        customer.setPincode(customerRequestDto.getPinCode());
        customer.setAadharNumber(customerRequestDto.getAadharNumber());
        customer.setPanNumber(customerRequestDto.getPanNumber());
        customer.setCustomerType(customerRequestDto.getCustomerType());
        customer.setStatus(customerRequestDto.getStatus());
        customer.setRegistrationDate(LocalDateTime.parse(customerRequestDto.getRegistrationDate()));
        customer.setUpdatedAt(LocalDateTime.parse(customerRequestDto.getUpdatedAt()));
        return customer;
    }
}
