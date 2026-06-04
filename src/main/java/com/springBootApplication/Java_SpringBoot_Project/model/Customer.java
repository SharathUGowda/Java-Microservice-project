package com.springBootApplication.Java_SpringBoot_Project.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long customerId;

    @NotBlank(message = "First name is required")
    private String firstName;
    @NotBlank(message = "lastName is required")
    private String lastName;
    @Column(name = "date_of_birth")
    @NotNull(message = "DateOfBrith is required")
    private LocalDate dateOfBrith;
    @NotBlank(message = "Gender is required")
    private String gender;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digit")
    private String mobileNumber;
    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Alternate mobile number must be 10 digits")
    private String alternateMobile;

    @NotBlank(message = "Address Line1 is required")
    private String addressLine1;

    private String addressLine2;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Pincode is required")
    @Pattern(regexp = "^[0-9]{6}$",
            message = "Pincode must be 6 digits")
    private String pincode;

    @NotBlank(message = "Aadhar number is required")
    @Pattern(regexp = "^[0-9]{12}$",
            message = "Aadhar number must be 12 digits")
    private String aadharNumber;

    @NotBlank(message = "PAN number is required")
    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
            message = "Invalid PAN format")
    private String panNumber;

    @NotBlank(message = "Customer type is required")
    private String customerType;

    @NotBlank(message = "Status is required")
    private String status;

    @NotNull(message = "Registration date is required")
    private LocalDateTime registrationDate;

    private LocalDateTime updatedAt;



}
