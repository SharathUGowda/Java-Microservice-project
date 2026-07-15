package com.springBootApplication.Java_SpringBoot_Project.Repository;

import com.springBootApplication.Java_SpringBoot_Project.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {


    Optional<UserInfo> findByName(String username);
}
