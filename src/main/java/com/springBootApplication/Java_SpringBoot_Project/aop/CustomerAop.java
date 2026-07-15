package com.springBootApplication.Java_SpringBoot_Project.aop;

import com.springBootApplication.Java_SpringBoot_Project.model.Customer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Date;

@Aspect
@Component
public class CustomerAop {


    @Before(value = "execution(*package com.springBootApplication.Java_SpringBoot_Project.controller. CustomerController*(..)")
    public void BeforeAdviceCustomer (JoinPoint joinPoint){
        System.out.println("Request the handle controller" + joinPoint.getSignature() + "Customer before Onboarding" + new Date());
    }

    @After(value = "execution(*package com.springBootApplication.Java_SpringBoot_Project.controller. CustomerController*(..))")
    public void AfterAdviceCustomer(JoinPoint joinPoint){
        System.out.println("Request the handle controller" + joinPoint.getSignature() + "Customer After Onboarding" + new Date());
    }

    @AfterReturning(value ="execution(*package com.springBootApplication.Java_SpringBoot_Project.controller. CustomerController*(..))", returning = "CustomerController")
    public void AfterAdviceRetuning(JoinPoint joinPoint, Customer customer) {
        System.out.println("Request the handle controller" + joinPoint.getSignature() + "Customer After success  Onboarding to plan" + new Date());
    }

    @AfterThrowing(value = "execution (*package com.springBootApplication.Java_SpringBoot_Project.service. updateCustomer*(..))", throwing = "Exception")
    public void AfterAdviceUpdateException(JoinPoint joinPoint, Exception e){
        System.out.println("new update the customer details throw exception"+ e.getMessage());
    }

    @Around(value = "execution (*package com.springBootApplication.Java_SpringBoot_Project.service. updateCustomer*(..))")
      public void AroundCustomerLog(ProceedingJoinPoint joinPoint){
        try{
            joinPoint.proceed();
        }catch (Throwable t){
           System.out.println("Inside the AroundCustomer Exception:"+ t.getMessage());
        }
    }
}
