package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class UpdateHospitalRequest {

    @NotBlank(message = "Id is Requires")
    private Long id;


    @NotBlank(message = "HospitalName is Requires")
    private String hospitalName;

    @NotBlank(message = "City is Requires")
    private String city;

    @NotBlank(message = "Address is Requires")
    private String address;

    @NotBlank(message = "Email is Requires")
    private String email;

    @NotBlank(message = "PhoneNumber is Requires")
    private String phoneNumber;

    @NotBlank(message = "UpdateBy is Requires")
    private String updateBy;

    //getter


    public @NotBlank(message = "Id is Requires") Long getId() {
        return id;
    }

    public @NotBlank(message = "Address is Requires") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is Requires") String getCity() {
        return city;
    }

    public @NotBlank(message = "Email is Requires") String getEmail() {
        return email;
    }

    public @NotBlank(message = "HouseName is Requires") String getHospitalName() {
        return hospitalName;
    }

    public @NotBlank(message = "PhoneNumber is Requires") String getPhoneNumber() {
        return phoneNumber;
    }

    public @NotBlank(message = "UpdateBy is Requires") String getUpdateBy() {
        return updateBy;
    }


    //setter


    public void setId(@NotBlank(message = "Id is Requires") Long id) {
        this.id = id;
    }

    public void setAddress(@NotBlank(message = "Address is Requires") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is Requires") String city) {
        this.city = city;
    }

    public void setEmail(@NotBlank(message = "Email is Requires") String email) {
        this.email = email;
    }

    public void setHospitalName(@NotBlank(message = "HospitalName is Requires") String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Requires") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdateBy(@NotBlank(message = "UpdateBy is Requires") String updateBy) {
        this.updateBy = updateBy;
    }

    public UpdateHospitalRequest(Long id, String address, String city, String email, String hospitalName, String phoneNumber, String updateBy) {
        this.id = id;
        this.address = address;
        this.city = city;
        this.email = email;
        this.hospitalName = hospitalName;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
    }


    @Override
    public String toString() {

        return "AddHospitalRequest{" +
                "id='" + id + '\'' +
                ",hospitalName='" + hospitalName + '\'' +
                ",address='" + address + '\'' +
                ",city='" + city + '\'' +
                ",email='" + email + '\'' +
                ",phoneNumber='" + phoneNumber + '\'' +
                ",updateBy='" + updateBy + '\'' +
                '}';
    }


}

