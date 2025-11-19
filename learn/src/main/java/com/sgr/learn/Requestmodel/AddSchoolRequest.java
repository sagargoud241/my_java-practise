package com.sgr.learn.Requestmodel;

import com.sgr.learn.Entity.School;
import jakarta.validation.constraints.NotBlank;

public class AddSchoolRequest {


    @NotBlank(message = "SchoolName is required")
    private String schoolName;

    @NotBlank(message = "ContactEmail is required")
    private  String contactEmail;

    @NotBlank(message = "ContactPhone is required")
    private Integer contactPhone;

    @NotBlank(message = "Address is required")
    private String  address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "CreatedBy is required")
    private String createdBy;






    /// Getter
    public @NotBlank(message = "Address is required") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is required") String getCity() {
        return city;
    }

    public @NotBlank(message = "ContactEmail is required") String getContactEmail() {
        return contactEmail;
    }

    public @NotBlank(message = "ContactPhone is required") Integer getContactPhone() {
        return contactPhone;
    }

    public @NotBlank(message = "CreatedBy is required") String getCreatedBy() {
        return createdBy;
    }

    public @NotBlank(message = "SchoolName is required") String getSchoolName() {
        return schoolName;
    }



    /// / Setter
    public void setAddress(@NotBlank(message = "Address is required") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is required") String city) {
        this.city = city;
    }

    public void setContactEmail(@NotBlank(message = "ContactEmail is required") String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public void setContactPhone(@NotBlank(message = "ContactPhone is required") Integer contactPhone) {
        this.contactPhone = contactPhone;
    }

    public void setCreatedBy(@NotBlank(message = "CreatedBy is required") String createdBy) {
        this.createdBy = createdBy;
    }

    public void setSchoolName(@NotBlank(message = "SchoolName is required") String schoolName) {
        this.schoolName = schoolName;
    }


    public AddSchoolRequest(){}


    public AddSchoolRequest(String schoolName,String contactEmail,Integer contactPhone,String address,String city,String createdBy ){
        this.schoolName=schoolName;
        this.contactEmail=contactEmail;
        this.contactPhone=contactPhone;
        this.address=  address;
        this.city=city;
        this.createdBy=createdBy;
    }

    @Override
    public String toString() {
        return "AddSchoolRequest{" +
                "schoolName='" + schoolName + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                ", contactPhone='" + contactPhone + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", createdBY='" + address + '\'' +
                '}';
    }

}


