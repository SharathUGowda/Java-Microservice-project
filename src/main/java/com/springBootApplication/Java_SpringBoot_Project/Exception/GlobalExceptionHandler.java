package com.springBootApplication.Java_SpringBoot_Project.Exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, String>> ExceptionHandler(CustomerNotFoundException ex) {
        log.warn("Email already exists {}", ex.getMessage());
        Map<String, String> body= new HashMap<>();
        body.put("LocalDateTime", LocalDateTime.now().toString());
        body.put("status", String.valueOf(HttpStatus.NOT_FOUND.value()));
        body.put("error", "RuntimeEorr");
        body.put("message", ex.getMessage());

        // ex.getBindingResult().getFeildError().forEach(
        // error -> errors.put(error.getFeild(), error.getDefaultMessage()));

        // return ResponsEntity.badRequest().body(errors);


        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}
