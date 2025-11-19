package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class UpdateHouseRequest {

    @NotBlank(message = "Id is Required")
    private Long id;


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

    @NotBlank(message="UpdatedBy is Requires")
    private String updatedBy;



    public UpdateHouseRequest(String address, String country, String email, String houseName, Long id, Integer phoneNumber, String updatedBy) {
        this.address = address;
        this.country = country;
        this.email = email;
        this.houseName = houseName;
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.updatedBy = updatedBy;
    }



    /// getter
    public @NotBlank(message = "Address is Requires") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is Requires") String getCountry() {
        return country;
    }

    public @NotBlank(message = "Email is Requires") String getEmail() {
        return email;
    }

    public @NotBlank(message = "HouseName is Requires") String getHouseName() {
        return houseName;
    }

    public @NotBlank(message = "Id is Required") Long getId() {
        return id;
    }

    public @NotBlank(message = "PhoneNumber is Requires") Integer getPhoneNumber() {
        return phoneNumber;
    }

    public @NotBlank(message = "UpdatedBy is Requires") String getUpdatedBy() {
        return updatedBy;
    }


    /// setter

    public void setAddress(@NotBlank(message = "Address is Requires") String address) {
        this.address = address;
    }

    public void setCountry(@NotBlank(message = "Country is Requires") String city) {
        this.country= country;
    }

    public void setEmail(@NotBlank(message = "Email is Requires") String email) {
        this.email = email;
    }

    public void setHouseName(@NotBlank(message = "HouseName is Requires") String houseName) {
        this.houseName = houseName;
    }

    public void setId(@NotBlank(message = "Id is Required") Long id) {
        this.id = id;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Requires") Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdatedBy(@NotBlank(message = "UpdatedBy is Requires") String updatedBy) {
        this.updatedBy = updatedBy;
    }


    @Override
    public String toString(){
        return "UpdateHouseRequest{" +
                ",id'"+ id + '\'' +
                "houseName='"+houseName+'\'' +
                ",address='"+address+'\'' +
                ",country='"+country+'\'' +
                ",email='"+email+'\'' +
                ",phoneNumber='"+phoneNumber+'\'' +
                ",updateBy='"+updatedBy+'\'' +
                '}';

    }

}
