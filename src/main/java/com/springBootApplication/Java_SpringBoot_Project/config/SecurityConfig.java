package com.springBootApplication.Java_SpringBoot_Project.config;

import com.springBootApplication.Java_SpringBoot_Project.service.CustomCustomerService;
import com.springBootApplication.Java_SpringBoot_Project.service.CustomerService;
import com.springBootApplication.Java_SpringBoot_Project.service.UserDeatilService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public UserDeatilService UserService(){
        return new CustomCustomerService();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.requestMatchers("/h2.console")
                .permitAll().anyRequest().authenticated()).httpBasic(withDefaults());
       return http.build();

    }



    @Bean
    public AuthenticationManager authenticationManager(CustomCustomerService customerService,PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.s(customerService); // ✅ set your custom service
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);          // ✅ set encoder

        return new ProviderManager(daoAuthenticationProvider);
    }
}
