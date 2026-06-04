package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.Exception.CustomerNotFoundException;
import com.springBootApplication.Java_SpringBoot_Project.Repository.CustomerRepository;
import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerRequestDto;
import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerResponseDto;
import com.springBootApplication.Java_SpringBoot_Project.mapper.CustomerMapper;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.Callable;

@Service
public class CustomerService {

    private static final Logger logger= LoggerFactory.getLogger(CustomerService.class);


    private final CustomerRepository customerRepository;


     @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponseDto addCustomer(CustomerRequestDto customerRequestDto) {
         logger.info("added new cutsomer who was login early");
         if(customerRepository.existsByEmail(customerRequestDto.getEmail())){
             throw new CustomerNotFoundException("A customer with this email" + "already exists " +
                     customerRequestDto.getEmail());
         }


        Customer newSaves = customerRepository.save(CustomerMapper.toModel(customerRequestDto));
        return CustomerMapper.custDto(newSaves);
    }
    
    public List<CustomerResponseDto> getCustomer(){

         logger.info("Get Customer who logged in yestarday");
        List<Customer> customer = customerRepository.findAll();

        List<CustomerResponseDto> customerResponseDtos= customer.stream()
                .map(customers -> CustomerMapper.custDto(customers)).toList();

        return customerResponseDtos;

    }

    public CustomerResponseDto updateCustomer(int CustomerId, CustomerRequestDto customerRequestDto){
       Customer customers = customerRepository.findById(CustomerId).orElseThrow(()-> new CustomerNotFoundException("Customer not found with ID:"+ CustomerId));

      customers.setFirstName(customerRequestDto.getFirstName());
      customers.setLastName(customerRequestDto.getLastName());
      customers.setDateOfBrith(LocalDate.parse(customerRequestDto.getDateOfBirth()));
      customers.setGender(customerRequestDto.getGender());
      customers.setEmail(customerRequestDto.getEmail());
      customers.setMobileNumber(customerRequestDto.getMobileNumber());
      customers.setAlternateMobile(customerRequestDto.getAlternateMobile());
      customers.setAddressLine1(customerRequestDto.getAddressLine1());
      customers.setAddressLine2(customerRequestDto.getAddressLine2());
      customers.setCity(customerRequestDto.getCity());
      customers.setState(customerRequestDto.getState());
      customers.setCountry(customerRequestDto.getCountry());
      customers.setPincode(customerRequestDto.getPinCode());
      customers.setAadharNumber(customerRequestDto.getAadharNumber());
      customers.setPanNumber(customerRequestDto.getPanNumber());
      customers.setCustomerType(customerRequestDto.getCustomerType());
      customers.setStatus(customerRequestDto.getStatus());
      customers.setRegistrationDate(LocalDateTime.parse(customerRequestDto.getRegistrationDate()));
      customers.setUpdatedAt(LocalDateTime.parse(customerRequestDto.getUpdatedAt()));

        Customer saved = customerRepository.save(customers);

        return CustomerMapper.custDto(saved);

    }

     public void deleteCustomer(int customerId){
         customerRepository.deleteById(customerId);
     }

//
//    //    @Transactional(progration = Progration.REQUIRED, isolation = Isolation.READ_COMMITTED)
//    public Customer addCustomer(Customer customer) {
//        log.info("Added into DB");
//        log.error("Adding in DB");
//        log.warn("Adding in a DB");
//
//        boolean validate =validateCustomername(customer.getName());
//        if(validate) {
//            return customerRepository.save(customer);
//        }else {
//            throw new RuntimeException("Invalid Name of Product");
//        }
//    }
//
//    @Cacheable("Customer")
//    public Customer getCustomer(int customerId) {
//        return customerRepository.findById(customerId).orElse(null);
//    }
//
//    public List<Customer> getAllCustomer() {
//        return customerRepository.findAll();
//    }
//
//    @CachePut("Customer")
//    public Customer updateCustomer(Customer customer, int CustomerId) {
//
//        Customer coun=customerRepository.findById(CustomerId).orElseThrow(() ->  new CustomerNotFoundException("Customer Not found id:"+ CustomerId));
//
//        coun.setName(customer.getName());
//        coun.setEmail(customer.getEmail());
//
//        return customerRepository.save(coun);
//    }



//    private boolean validateCustomername(String name){
//        return  name !=null && !name.isEmpty();
//    }
//
//    public List<Customer> getAllPageAndSorting(int page, int size) {
//        return (List<Customer>) customerRepository.findAll(PageRequest.of(page, size));
//    }

//    @CacheEvict
//    public void deleteById(int customerId) {
//       System.out.println("Delete the Customer data");
//        customerRepository.deleteById(customerId);
//    }



    // @Scheduled(fixedRate = 10000)
//    @Scheduled(initialDelay = 5000, fixedDelay = 5000)
//    @Scheduled(cron = "* * * * * *")
//    public void processingPendingEmail(){
//         List<Customer> customers=customerRepository.findAll();
//         customers.forEach(customer -> {customer.setEmail("Sharu@gmail");
//
//         System.out.println(customers.getClass());
//         customerRepository.save(customer);
//         });
//         System.out.println("Processing pending customer"+ customers.size());
//    }
}
