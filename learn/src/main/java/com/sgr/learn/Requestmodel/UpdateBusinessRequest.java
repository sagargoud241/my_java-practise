package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class UpdateBusinessRequest {

    @NotBlank(message = "ID is Required")
    private Long id;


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


    @NotBlank(message = "UpdateBy is Required")
    private String updatedBy;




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

    public @NotBlank(message = "Email is Required") String getEmail() {
        return email;
    }

    public @NotBlank(message = "ID is Required") Long getId() {
        return id;
    }

    public @NotBlank(message = "Industry is Required") String getIndustry() {
        return industry;
    }

    public @NotBlank(message = "PhoneNumber is Required") String getPhoneNumber() {
        return phoneNumber;
    }

    public @NotBlank(message = "UpdateBy is Required") String getUpdatedBy() {
        return updatedBy;
    }



    //setter


    public void setAddress(@NotBlank(message = "Address is Required") String address) {
        this.address = address;
    }

    public void setBusinessName(@NotBlank(message = "BusinessName is Required") String businessName) {
        this.businessName = businessName;
    }

    public void setBusinessType(@NotBlank(message = "BusinessType is Required") String businessType) {
        this.businessType = businessType;
    }

    public void setEmail(@NotBlank(message = "Email is Required") String email) {
        this.email = email;
    }

    public void setId(@NotBlank(message = "ID is Required") Long id) {
        this.id = id;
    }

    public void setIndustry(@NotBlank(message = "Industry is Required") String industry) {
        this.industry = industry;
    }

    public void setPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdatedBy(@NotBlank(message = "UpdateBy is Required") String updatedBy) {
        this.updatedBy = updatedBy;
    }


    //Constructor


    public UpdateBusinessRequest(String address, String businessName, String businessType, String email, long id, String industry, String phoneNumber, String updatedBy) {
        this.address = address;
        this.businessName = businessName;
        this.businessType = businessType;
        this.email = email;
        this.id = id;
        this.industry = industry;
        this.phoneNumber = phoneNumber;
        this.updatedBy = updatedBy;
    }




    @Override

    public String toString() {
        return "AddBusinessRequest{" +
                "id='"+id+'\'' +
                "businessName='"+businessName+'\'' +
                ",businessType='"+businessType+'\'' +
                ",industry='"+industry+'\'' +
                ",address='"+address+'\'' +
                ",email='"+email+'\'' +
                ",phoneNumber='"+phoneNumber+'\'' +
                ",updatedBy='"+updatedBy +

                '}';
    }

}
