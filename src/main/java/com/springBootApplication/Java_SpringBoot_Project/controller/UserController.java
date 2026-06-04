package com.springBootApplication.Java_SpringBoot_Project.controller;

import com.springBootApplication.Java_SpringBoot_Project.Repository.UserRepository;
import com.springBootApplication.Java_SpringBoot_Project.model.AuthRequest;
import com.springBootApplication.Java_SpringBoot_Project.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("User")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;


    @PostMapping("/auth")
    public String authentication(@RequestBody AuthRequest authRequest) {
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                                       authRequest.getUsername(), authRequest.getPassword()));

        if(authenticate.isAuthenticated()){
            jwtService.generateToken(authRequest.getUsername());
        }
        return null;
    }
}
