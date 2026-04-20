package com.springBootApplication.Java_SpringBoot_Project.Exception;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {

    private LocalDateTime timeStamp;
    private String status;
    private String error;
    private String message;
    private String path;
}
