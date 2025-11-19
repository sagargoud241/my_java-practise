package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class AddBusinessRequest {

    @NotBlank(message = "BusinessName is Required")
    private String businessName;


    @NotBlank(message = "BusinessType is Required")
    private String businessType;


    @NotBlank(message = "Industry is Required")
    private String industry;


    @NotBlank(message = "Address is Required")
    private String address;


    @NotBlank(message = "Email is Required")
    private String email;


    @NotBlank(message = "PhoneNumber is Required")
    private String phoneNumber;


    @NotBlank(message = "CreatedBy is Required")
    private String createdBy;


   //getter

    public @NotBlank(message = "Address is Required") String getAddress() {
        return address;
    }

    public @NotBlank(message = "BusinessName is Required") String getBusinessName() {
        return businessName;
    }

    public @NotBlank(message = "BusinessType is Required") String getBusinessType() {
        return businessType;
    }

    public @NotBlank(message = "CreatedBy is Required") String getCreatedBy() {
        return createdBy;
    }

    public @NotBlank(message = "Email is Required") String getEmail() {
        return email;
    }

    public @NotBlank(message = "Industry is Required") String getIndustry() {
        return industry;
    }

    public @NotBlank(message = "PhoneNumber is Required") String getPhoneNumber() {
        return phoneNumber;
    }


    //Setter


    public void setAddress(@NotBlank(message = "Address is Required") String address) {
        this.address = address;
    }

    public void setBusinessName(@NotBlank(message = "BusinessName is Required") String businessName) {
        this.businessName = businessName;
    }

    public void setBusinessType(@NotBlank(message = "BusinessType is Required") String businessType) {
        this.businessType = businessType;
    }

    public void setCreatedBy(@NotBlank(message = "CeatedBy is Required") String createdBy) {
        this.createdBy = createdBy;
    }

    public void setEmail(@NotBlank(message = "Email is Required") String email) {
        this.email = email;
    }

    public void setIndustry(@NotBlank(message = "Industry is Required") String industry) {
        this.industry = industry;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }



    public AddBusinessRequest(){}

    public AddBusinessRequest(String address, String businessName, String businessType, String createdBy, String email, String industry, String phoneNumber) {
        this.address = address;
        this.businessName = businessName;
        this.businessType = businessType;
        this.createdBy = createdBy;
        this.email = email;
        this.industry = industry;
        this.phoneNumber = phoneNumber;
    }


        @Override

        public String toString() {
            return "AddBusinessRequest{" +
                    "businessName='"+businessName+'\'' +
                    ",businessType='"+businessType+'\'' +
                    ",industry='"+industry+'\'' +
                    ",address='"+address+'\'' +
                    ",email='"+email+'\'' +
                    ",phoneNumber='"+phoneNumber+'\'' +
                    ",createdBy='"+createdBy +

                    '}';
        }




}
