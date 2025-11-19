package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.*;

public class AddPersonRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z]+$", message = "First name must contain only letters")
    private String firstName;


    @Size(max = 50, message = "Middle name cannot exceed 50 characters")
    @Pattern(regexp = "^[A-Za-z]*$", message = "Middle name must contain only letters")
    private String middleName;


    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Last name must contain only letters")
    private String lastName;


    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 255, message = "Address must be between 5 and 255 characters")
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$", message = "Address can contain letters, numbers, spaces, commas, periods, and hyphens")
    private String address;


    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "City must contain only letters and spaces")
    private String city;


    @NotBlank(message = "Phone number is required")
    @Size(min = 7, max = 15, message = "Phone number must be between 7 and 15 digits")
    @Pattern(regexp = "^[0-9]+$", message = "Phone number must contain digits only")
    private String phoneNumber;



    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;



    @NotBlank(message = "CreatedBy is required")
    @Size(min = 2, max = 50, message = "CreatedBy must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z0-9_.-]+$", message = "CreatedBy can contain letters, numbers, underscores, periods, and hyphens")
    private String createdBy;


    // getter

    public @NotBlank(message = "Address is required") @Size(min = 5, max = 255, message = "Address must be between 5 and 255 characters") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$", message = "Address can contain letters, numbers, spaces, commas, periods, and hyphens") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is required") @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters") @Pattern(regexp = "^[A-Za-z ]+$", message = "City must contain only letters and spaces") String getCity() {
        return city;
    }

    public @NotBlank(message = "CreatedBy is required") @Size(min = 2, max = 50, message = "CreatedBy must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z0-9_.-]+$", message = "CreatedBy can contain letters, numbers, underscores, periods, and hyphens") String getCreatedBy() {
        return createdBy;
    }

    public @NotBlank(message = "Email is required") @Email(message = "Invalid email format") @Size(max = 100, message = "Email cannot exceed 100 characters") String getEmail() {
        return email;
    }

    public @NotBlank(message = "First name is required") @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z]+$", message = "First name must contain only letters") String getFirstName() {
        return firstName;
    }

    public @NotBlank(message = "Last name is required") @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z]+$", message = "Last name must contain only letters") String getLastName() {
        return lastName;
    }

    public @Size(max = 50, message = "Middle name cannot exceed 50 characters") @Pattern(regexp = "^[A-Za-z]*$", message = "Middle name must contain only letters") String getMiddleName() {
        return middleName;
    }

    public @NotBlank(message = "Phone number is required") @Size(min = 7, max = 15, message = "Phone number must be between 7 and 15 digits") @Pattern(regexp = "^[0-9]+$", message = "Phone number must contain digits only") String getPhoneNumber() {
        return phoneNumber;
    }


//
//    public @NotBlank(message = "Address is Required") String getAddress() {
//        return address;
//    }
//
//    public @NotBlank(message = "City is Required") String getCity() {
//        return city;
//    }
//
//    public @NotBlank(message = "CreatedBy is Required") String getCreatedBy() {
//        return createdBy;
//    }
//
//    public @NotBlank(message = "Email is Required") String getEmail() {
//        return email;
//    }
//
//    public @NotBlank(message = "FirstName is Required") String getFirstName() {
//        return firstName;
//    }
//
//    public @NotBlank(message = "LastName is Required") String getLastName() {
//        return lastName;
//    }
//
//    public String getMiddleName() {
//        return middleName;
//    }
//
//    public @NotBlank(message = "PhoneNumber is Required") String getPhoneNumber() {
//        return phoneNumber;
//    }


    //setter

    public void setAddress(@NotBlank(message = "Address is required") @Size(min = 5, max = 255, message = "Address must be between 5 and 255 characters") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$", message = "Address can contain letters, numbers, spaces, commas, periods, and hyphens") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is required") @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters") @Pattern(regexp = "^[A-Za-z ]+$", message = "City must contain only letters and spaces") String city) {
        this.city = city;
    }

    public void setCreatedBy(@NotBlank(message = "CreatedBy is required") @Size(min = 2, max = 50, message = "CreatedBy must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z0-9_.-]+$", message = "CreatedBy can contain letters, numbers, underscores, periods, and hyphens") String createdBy) {
        this.createdBy = createdBy;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Email(message = "Invalid email format") @Size(max = 100, message = "Email cannot exceed 100 characters") String email) {
        this.email = email;
    }

    public void setFirstName(@NotBlank(message = "First name is required") @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z]+$", message = "First name must contain only letters") String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(@NotBlank(message = "Last name is required") @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters") @Pattern(regexp = "^[A-Za-z]+$", message = "Last name must contain only letters") String lastName) {
        this.lastName = lastName;
    }

    public void setMiddleName(@Size(max = 50, message = "Middle name cannot exceed 50 characters") @Pattern(regexp = "^[A-Za-z]*$", message = "Middle name must contain only letters") String middleName) {
        this.middleName = middleName;
    }

    public void setPhoneNumber(@NotBlank(message = "Phone number is required") @Size(min = 7, max = 15, message = "Phone number must be between 7 and 15 digits") @Pattern(regexp = "^[0-9]+$", message = "Phone number must contain digits only") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


//    public void setAddress(@NotBlank(message = "Address is Required") String address) {
//        this.address = address;
//    }
//
//    public void setCity(@NotBlank(message = "City is Required") String city) {
//        this.city = city;
//    }
//
//    public void setCreatedBy(@NotBlank(message = "CreatedBy is Required") String createdBy) {
//        this.createdBy = createdBy;
//    }
//
//    public void setEmail(@NotBlank(message = "Email is Required") String email) {
//        this.email = email;
//    }
//
//    public void setFirstName(@NotBlank(message = "FirstName is Required") String firstName) {
//        this.firstName = firstName;
//    }
//
//    public void setLastName(@NotBlank(message = "LastName is Required") String lastName) {
//        this.lastName = lastName;
//    }
//
//    public void setMiddleName(String middleName) {
//        this.middleName = middleName;
//    }
//
//    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber) {
//        this.phoneNumber = phoneNumber;
//    }

    public AddPersonRequest(){}

    public AddPersonRequest(String address, String city, String createdBy, String email, String firstName, String lastName, String middleName, String phoneNumber) {
        this.address = address;
        this.city = city;
        this.createdBy = createdBy;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.phoneNumber = phoneNumber;
    }

    @Override

    public String toString(){
        return "AddPersonRequest{" +
            "firstName='" + firstName + '\'' +
            "middleName='" + middleName + '\'' +
            "lastName='" + lastName + '\'' +
            "address='" + address + '\'' +
            "city='" + city + '\'' +
            "email='" + email + '\'' +
            "phoneNumber='" + phoneNumber + '\'' +
            "createdBy='" + createdBy + '\'' +
            '}';
    }
}
