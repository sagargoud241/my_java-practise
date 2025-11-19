package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class AddHospitalRequest {
    @NotBlank(message = "HospitalName is Required")
    private String hospitalName;

    @NotBlank(message = "Address is Required")
    private String address;

    @NotBlank(message = "City is Required")
    private String city;

    @NotBlank(message = "PhoneNumber is Required")
    private String phoneNumber;

    @NotBlank(message = "Email is Required")
    private String email;

    @NotBlank(message = "CreatedBY is Required")
    private String createdBy;


    //Getter

    public @NotBlank(message = "Address is Required") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is Required") String getCity() {
        return city;
    }

    public @NotBlank(message = "CreatedBY is Required") String getCreatedBy() {
        return createdBy;
    }

    public @NotBlank(message = "Email is Required") String getEmail() {
        return email;
    }

    public @NotBlank(message = "HospitalName is Required") String getHospitalName() {
        return hospitalName;
    }

    public @NotBlank(message = "PhoneNumber is Required") String getPhoneNumber() {
        return phoneNumber;
    }


    //Setter


    public void setAddress(@NotBlank(message = "Address is Required") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is Required") String city) {
        this.city = city;
    }

    public void setCreatedBy(@NotBlank(message = "CreatedBY is Required") String createdBy) {
        this.createdBy = createdBy;
    }

    public void setEmail(@NotBlank(message = "Email is Required") String email) {
        this.email = email;
    }

    public void setHospitalName(@NotBlank(message = "HospitalName is Required") String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public AddHospitalRequest(){}

    public AddHospitalRequest(String address, String city, String createdBy, String email, String hospitalName, String phoneNumber) {
        this.address = address;
        this.city = city;
        this.createdBy = createdBy;
        this.email = email;
        this.hospitalName = hospitalName;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString(){
        return "AddHospitalRequest{"+
        "hospitalName='"+hospitalName+'\'' +
        "address='"+address+'\'' +
        "city='"+city+'\'' +
        "phoneNumber='"+phoneNumber+'\'' +
        "email='"+email+'\'' +
        "createdBy='"+createdBy+'\'' +
        '}';
    }
}
