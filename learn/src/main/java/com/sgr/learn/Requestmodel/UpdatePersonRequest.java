package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class UpdatePersonRequest {


    @NotBlank(message = "Id is Required")
    private Long id;

    @NotBlank(message = "FirstName is Required")
    private String firstName;

    private String middleName;

    @NotBlank(message = "LastName is Required")
    private String lastName;


    @NotBlank(message = "Address is Required")
    private String address;


    @NotBlank(message = "City is Required")
    private String city;

    @NotBlank(message = "PhoneNumber is Required")
    private String phoneNumber;


    @NotBlank(message = "Email is Required")
    private String email;

    @NotBlank(message = "UpdateBy is Required")
    private String updateBy;

    //getter


    public @NotBlank(message = "Address is Required") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is Required") String getCity() {
        return city;
    }

    public @NotBlank(message = "Email is Required") String getEmail() {
        return email;
    }

    public @NotBlank(message = "FirstName is Required") String getFirstName() {
        return firstName;
    }

    public @NotBlank(message = "Id is Required") Long getId() {
        return id;
    }

    public @NotBlank(message = "LastName is Required") String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public @NotBlank(message = "PhoneNumber is Required") String getPhoneNumber() {
        return phoneNumber;
    }

    public @NotBlank(message = "UpdateBy is Required") String getUpdateBy() {
        return updateBy;
    }


    //setter


    public void setAddress(@NotBlank(message = "Address is Required") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is Required") String city) {
        this.city = city;
    }

    public void setEmail(@NotBlank(message = "Email is Required") String email) {
        this.email = email;
    }

    public void setFirstName(@NotBlank(message = "FirstName is Required") String firstName) {
        this.firstName = firstName;
    }

    public void setId(@NotBlank(message = "Id is Required") Long id) {
        this.id = id;
    }

    public void setLastName(@NotBlank(message = "LastName is Required") String lastName) {
        this.lastName = lastName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdateBy(@NotBlank(message = "UpdateBy is Required") String updateBy) {
        this.updateBy = updateBy;
    }


    //constructor


    public UpdatePersonRequest(String address, String city, String email, String firstName, Long id, String lastName, String middleName, String phoneNumber, String updateBy) {
        this.address = address;
        this.city = city;
        this.email = email;
        this.firstName = firstName;
        this.id = id;
        this.lastName = lastName;
        this.middleName = middleName;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
    }

    @Override
    public String toString(){
        return "UpdatePersonRequest{" +
                     "id='" + id + '\'' +
                    "firstName='" + firstName + '\'' +
                    "middleName='" + middleName + '\'' +
                    "lastName='" + lastName + '\'' +
                    "address='" + address + '\'' +
                    "city='" + city + '\'' +
                    "email='" + email + '\'' +
                    "phoneNumber='" + phoneNumber + '\'' +
                    "updateBy='" + updateBy + '\'' +
                    '}';

    }

}
