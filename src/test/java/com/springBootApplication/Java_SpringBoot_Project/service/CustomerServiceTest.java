package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.Repository.CustomerRepository;
import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.times;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    CustomerService customerService;

    @BeforeAll
    public static void init(){
        System.out.println("BeforeEachAll");
    }

    @BeforeEach
    public void initEachTest(){
        System.out.println("Run BeforeEach");
    }

    @Test
    void addCustomerShouldAddCustomerService(){

        Customer customer=new Customer(1, "sharu");
        customer.setId(1);
        customer.setName("Sharu");
        customer.setEmail("sharu@gmail.com");

        when(customerRepository.save(customer)).thenReturn(customer);
        System.out.println("Customer add deatils");

        Customer addCustomer= customerService.addCustomer(customer);

        assertEquals(customer.getId(), addCustomer.getId());
//        Assertions.assertNotNull(addCustomer);
//        Assertions.assertTrue(customer.getId()==2);
    }

    @Test
    void getCustomerShouldReturnCustomer() {
        // Arrange
        Customer customer = new Customer(1, "John Doe");
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));

        // Act
        Customer result = customerService.getCustomer(1);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("John Doe", result.getName());
        verify(customerRepository, times(1)).findById(1);
    }

    @Test
    void testPrivateMethod_validateCustomerName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateCustomerName=CustomerService.class.getDeclaredMethod("validateCustomerName", String.class);

       validateCustomerName.setAccessible(true);

       Boolean customer = (Boolean) validateCustomerName.invoke(customerService, "Sharu");

       assertTrue(customer);
    }

    @Test
    void testPrivateMethod_validateCustomerNameInvalid() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateCustomerNameInvalid=CustomerService.class.getDeclaredMethod("InvalidCustomerName", String.class);

        validateCustomerNameInvalid.setAccessible(true);

        Boolean customer = (Boolean) validateCustomerNameInvalid.invoke(customerService, "");

        assertTrue(customer);
    }


    @AfterAll
    public static void AfterAllDestroy(){
        System.out.println("AfterAll clean up");
    }

    @AfterEach
    public void AfterEachDestroy(){
        System.out.println("AfterEachDestroy");
    }
}
