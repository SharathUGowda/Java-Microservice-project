package com.springBootApplication.Java_SpringBoot_Project.controller;

import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerRequestDto;
import com.springBootApplication.Java_SpringBoot_Project.dto.CustomerResponseDto;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import com.springBootApplication.Java_SpringBoot_Project.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@Tag(name = "Customer", description = "API for managing Customer")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    @PostMapping("/addCustomer")
    @Operation(summary = "Post a Customer")
    public ResponseEntity<CustomerResponseDto> addCustomer(@Valid @RequestBody CustomerRequestDto customerRequestDto) {
     CustomerResponseDto saveCustomer=customerService.addCustomer(customerRequestDto);

     return ResponseEntity.ok().body(saveCustomer);
    }

    @GetMapping("/getCustomer")
    @Operation(summary = "Get a Customer")
    public ResponseEntity<List<CustomerResponseDto>> getCustomer(){
        List<CustomerResponseDto> customerDto = customerService.getCustomer();
        return new ResponseEntity<>(customerDto, HttpStatus.OK);
    }

    @PutMapping("/updateCustomer/{customerId}")
    @Operation(summary = "Update the customer")
    public ResponseEntity<CustomerResponseDto> updateCust(@PathVariable int customerId, @Validated({
        Default.class})
     @RequestBody CustomerRequestDto customerRequestDto) {
        CustomerResponseDto customerResponseDto = customerService.updateCustomer(customerId, customerRequestDto);
        return new ResponseEntity<>(customerResponseDto, HttpStatus.OK);
    }

    @DeleteMapping("/deleteCustomer/{customerId}")
    @Operation(summary = "Delete a customer")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int customerId){
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping("/getCustomer/{id}")
//    public ResponseEntity<?> getCustomer(@PathVariable("id") int CustomerId) {
//        Customer getCutomer =customerService.getCustomer(CustomerId);
//        return new ResponseEntity<>(getCutomer, HttpStatus.OK);
//    }
//
//    @GetMapping("/getCustomer")
//    public ResponseEntity<List<Customer>> getCustomer() {
//        List<Customer> getCutomer2 = customerService.getAllCustomer();
//        return new ResponseEntity<>(getCutomer2, HttpStatus.OK);
//    }
//
//    @PutMapping("/updateCust/{id}")
//    public ResponseEntity<?> updateCustomer(@RequestBody Customer customer, @PathVariable("id") int CustomerId) {
//        Customer update=customerService.updateCustomer(customer, CustomerId);
//        return new ResponseEntity<>(update, HttpStatus.OK);
//    }
//
//    @DeleteMapping("id")
//    public void deleteByCustomer(@PathVariable int CustomerId){
//        customerService.deleteById(CustomerId);
//    }
//
//    @GetMapping("/page")
//    public List<Customer> pageAndSortingCustomer(@RequestParam int page, @RequestParam int size){
//       return customerService.getAllPageAndSorting(page, size);
//    }
}
