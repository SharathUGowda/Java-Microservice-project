package com.springBootApplication.Java_SpringBoot_Project.filter;

import com.springBootApplication.Java_SpringBoot_Project.Utils.JWTUtil;
import com.springBootApplication.Java_SpringBoot_Project.service.CustomCustomerService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.weaver.patterns.IToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    JWTUtil jwtUtil;

    CustomCustomerService customCustomerService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String token=null;
        String username=null;
        if(authHeader!=null && authHeader.startsWith("Bearer")) {
            token = authHeader.substring(6);

            username= jwtUtil.extractUsername(token);

        }

        if(username !=null && SecurityContextHolder.getContext().getAuthentication() ==null) {

            UserDetails userDetails = customCustomerService.loadCustomerByCustName(username);
            if(jwtUtil.validateToken(username, userDetails, token)){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

        }
     filterChain.doFilter(request, response);

    }
}
