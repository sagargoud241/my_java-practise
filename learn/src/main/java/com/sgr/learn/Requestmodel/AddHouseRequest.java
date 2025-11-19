package com.sgr.learn.Requestmodel;


import jakarta.validation.constraints.NotBlank;

public class AddHouseRequest {

    @NotBlank(message="HouseName is Requires")
    private String houseName;

    @NotBlank(message="Country is Requires")
    private String country;

    @NotBlank(message="Address is Requires")
    private String address;

    @NotBlank(message="Email is Requires")
    private String email;

    @NotBlank(message="PhoneNumber is Requires")
    private Integer phoneNumber;

    @NotBlank(message="CreatedBy is Requires")
    private String createdBy;


    /// Getter

    public @NotBlank(message = "Address is Requires") String getAddress() {
        return address;
    }

    public @NotBlank(message = "Country is Requires") String getCountry() {
        return country;
    }

    public @NotBlank(message = "CreatedBy is Requires") String getCreatedBy() {
        return createdBy;
    }

    public @NotBlank(message = "Email is Requires") String getEmail() {
        return email;
    }

    public @NotBlank(message = "HouseName is Requires") String getHouseName() {
        return houseName;
    }

    public @NotBlank(message = "PhoneNumber is Requires") Integer getPhoneNumber() {
        return phoneNumber;
    }






    /// /Setter

    public void setAddress(@NotBlank(message = "Address is Requires") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is Requires") String country) {
        this.country = country;
    }

    public void setCreatedBy(@NotBlank(message = "CreatedBy is Requires") String creadtedBy) {
        this.createdBy = creadtedBy;
    }

    public void setEmail(@NotBlank(message = "Email is Requires") String email) {
        this.email = email;
    }

    public void setHouseName(@NotBlank(message = "HouseName is Requires") String houseName) {
        this.houseName = houseName;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Requires") Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public AddHouseRequest(){}

    public AddHouseRequest(String address, String country, String email, String houseName, Integer phoneNumber,String createdBy) {
        this.address = address;
        this.country = country;
        this.email = email;
        this.houseName = houseName;
        this.phoneNumber = phoneNumber;
        this.createdBy=createdBy;
    }


    @Override
    public String toString(){

        return "AddHouseRequest{" +
                "houseName='"+houseName+'\'' +
                ",address='"+address+'\'' +
                ",country='"+country+'\'' +
                ",email='"+email+'\'' +
                ",phoneNumber='"+phoneNumber+'\'' +
                ",createdBy='"+createdBy+'\'' +
                '}';
    }



}
