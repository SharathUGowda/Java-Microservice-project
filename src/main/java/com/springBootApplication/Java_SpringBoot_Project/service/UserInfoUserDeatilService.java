package com.springBootApplication.Java_SpringBoot_Project.service;

import com.springBootApplication.Java_SpringBoot_Project.Repository.UserInfoRepository;
import com.springBootApplication.Java_SpringBoot_Project.config.UserInfoDeatils;
import com.springBootApplication.Java_SpringBoot_Project.model.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserInfoUserDeatilService implements UserDetailsService {

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> userdetails = userInfoRepository.findByName(username);

        return userdetails.map(UserInfoDeatils::new).orElseThrow(()-> new UsernameNotFoundException("User not found"+ username));

    }
}
