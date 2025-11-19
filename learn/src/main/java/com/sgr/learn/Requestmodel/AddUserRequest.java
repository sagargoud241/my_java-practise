package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import static org.springframework.data.jpa.domain.AbstractAuditable_.createdBy;

public class AddUserRequest {

    @NotBlank(message = "First name is required")
    private String firstName;


    private String middleName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    private String email;


    private String nativeName;

    @NotBlank(message = "Address is required")
    private String address;


    private String city;


    private String state;

    @NotBlank(message = "PhoneNumber is required")
    private String phoneNumber;

    @NotBlank(message = "password is required")
    private String password;

    // --- Constructors ---
    public AddUserRequest() {
    }

    public AddUserRequest(String firstName, String middleName, String lastName,
                          String email, String nativeName, String addresss,
                          String city, String state, String phoneNumber, String password) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.nativeName = nativeName;
        this.address = addresss;
        this.city = city;
        this.state = state;
        this.phoneNumber = phoneNumber;
        this.password = password;

    }

    // --- Getters & Setters ---
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        ;
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return lastName;
    }

    public void SetEmail(String email) {
        this.email = email;
    }

    public String getNativeName() {
        return nativeName;
    }

    public void setFullName(String nativeName) {
        this.nativeName = nativeName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    @Override
    public String toString() {
        return "AddUserRequest{" +
                "firstName='" + firstName + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", nativeName='" + nativeName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}