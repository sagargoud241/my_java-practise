package com.sgr.learn.Requestmodel;

import jakarta.validation.constraints.NotBlank;

public class UpdateSchoolRequest {

    @NotBlank(message = "Id is Required")
    private Long id;

    @NotBlank(message = "SchoolName is Required")
    private String schoolName;

    @NotBlank(message = "ContactEmail is Required")
    private String contactEmail;

    @NotBlank(message = "ContactPhone is Required")
    private Integer contactPhone;

    @NotBlank(message = "Address is Required")
    private String address;

    @NotBlank(message = "City is Required")
    private String city;

    @NotBlank(message = "UpdateBy is Required")
    private String updateBy;



    public UpdateSchoolRequest(String address, String city, String contactEmail, Integer contactPhone, Long id, String schoolName, String updateBy) {
        this.address = address;
        this.city = city;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.id = id;
        this.schoolName = schoolName;
        this.updateBy = updateBy;
    }



/// /Getter
    public @NotBlank(message = "Address is Required") String getAddress() {
        return address;
    }

    public @NotBlank(message = "City is Required") String getCity() {
        return city;
    }

    public @NotBlank(message = "ContactEmail is Required") String getContactEmail() {
        return contactEmail;
    }

    public @NotBlank(message = "ContactPhone is Required") Integer getContactPhone() {
        return contactPhone;
    }

    public @NotBlank(message = "Id is Required") Long getId() {
        return id;
    }

    public @NotBlank(message = "SchoolName is Required") String getSchoolName() {
        return schoolName;
    }

    public @NotBlank(message = "UpdateBy is Required") String getUpdateBy() {
        return updateBy;
    }


    /// setter
    public void setAddress(@NotBlank(message = "Address is Required") String address) {
        this.address = address;
    }

    public void setCity(@NotBlank(message = "City is Required") String city) {
        this.city = city;
    }

    public void setContactEmail(@NotBlank(message = "ContactEmail is Required") String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public void setContactPhone(@NotBlank(message = "ContactPhone is Required") Integer contactPhone) {
        this.contactPhone = contactPhone;
    }

    public void setId(@NotBlank(message = "Id is Required") Long id) {
        this.id = id;
    }

    public void setSchoolName(@NotBlank(message = "SchoolName is Required") String schoolName) {
        this.schoolName = schoolName;
    }

    public void setUpdateBy(@NotBlank(message = "UpdateBy is Required") String updateBy) {
        this.updateBy = updateBy;
    }



    @Override
    public String toString() {
        return "UpdateSchoolRequest{" +
                ",id'"+ id + '\'' +
                ",schoolName'"+ schoolName + '\'' +
                ",contactEmail'"+ contactEmail + '\'' +
                ",contactPhone'"+ contactPhone + '\'' +
                ",address'"+ address + '\'' +
                ",city'"+ city + '\'' +
                ",updateBy='"+updateBy+'\'' +
                '}';
    }

}
