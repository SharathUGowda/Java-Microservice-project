package com.springBootApplication.Java_SpringBoot_Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
public class JavaSpringBootProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaSpringBootProjectApplication.class, args);

	}

}
