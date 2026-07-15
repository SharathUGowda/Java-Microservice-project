package com.springBootApplication.Java_SpringBoot_Project.config;


import com.springBootApplication.Java_SpringBoot_Project.Filter.JwtAuthFilter;
import com.springBootApplication.Java_SpringBoot_Project.service.UserInfoUserDeatilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig{

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

  @Bean
    public UserDetailsService userDetailsService(){
//      UserDetails user= User.withUsername("ganavi")
//              .password(encoder.encode("Gwd1"))
//              .roles("User")
//              .build();
//
//      UserDetails admin=User.withUsername("Thanu")
//              .password(encoder.encode("Gwd2"))
//              .roles("ADMIN")
//              .build();
//
//      return new InMemoryUserDetailsManager(user, admin);

      return new UserInfoUserDeatilService();


  }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/customer/public/**","/customer/authenticate").permitAll()
                .requestMatchers("/customer/private/**").authenticated()
        )
                .sessionManagement(
                        session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class).build();
    }



    @Bean
   public PasswordEncoder passwordEncoder(){
      return new BCryptPasswordEncoder();
  }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider= new DaoAuthenticationProvider(userDetailsService());
       // authenticationProvider.setUserDetailsService(userDetailsService());
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
      return config.getAuthenticationManager();

    }
}
