package com.springBootApplication.Java_SpringBoot_Project.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

public class CustomerRequestDto {

    @NotBlank(message = "firstName is required")
    @Size(max = 100, message = "Name Cannot exceed 100 character")
    private String firstName;

    @NotBlank(message = "lastname is required")
    @Size(max=100, message = "Name Cannot exceed 100 character")
    private String lastName;


    @NotBlank(message = "DateOfBrith is required")
    private String dateOfBirth;
    @NotBlank(message = "gender is required")
    private String gender;
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be digit 100")
    private String mobileNumber;

    @Pattern(regexp = "^[6-9]\\d{9}$", message = "alternateMobile number must be digit 100")
    private String alternateMobile;

    @NotBlank(message = "addressLine1 is required")
    private String addressLine1;
    @NotBlank(message = "addressLine2 is required")
    private String addressLine2;
    @NotBlank(message = "city is required")
    private String city;
    @NotBlank(message = "state is required")
    private String state;
    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "pinCode is required")
    @Pattern(regexp = "^[0-9]{6}$", message = "pinCode must be 6 digit")
    private String pinCode;

    @NotBlank(message = "aadharNumber is required")
    @Pattern(regexp = "^[0-9]{12}$", message = "aadharNumber must be 12 digit")
    private String aadharNumber;

    @NotBlank(message = "panNumber is required")
    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid Pan number")
    private String panNumber;
    @NotBlank(message = "customerType is required")
    private String customerType;
    @NotBlank(message = "status is required")
    private String status;
    @NotBlank(message = "registrationDate is required")
    private String registrationDate;
    @NotBlank(message = "updatedAt is required")
    private String updatedAt;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBrith(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAlternateMobile() {
        return alternateMobile;
    }

    public void setAlternateMobile(String alternateMobile) {
        this.alternateMobile = alternateMobile;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
