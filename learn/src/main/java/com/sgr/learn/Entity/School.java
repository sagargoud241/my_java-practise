package com.sgr.learn.Entity;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.time.LocalDateTime;

@Entity
@Table(name="school")
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private long id;


    @Column(name = "School_name", nullable = false)
    private String schoolName;

    @Column(name = "contact_Email",nullable = false )
    private String contactEmail;

    @Column(name = "contact_phone", nullable = false)
    private Integer contactPhone;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "update_date")
    private LocalDateTime updateDate;

    @Column(name = "update_by")
    private String updateBy;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }




    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }




    public Integer getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(Integer contactPhone) {
        this.contactPhone = contactPhone;
    }





    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }






    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }





    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void SetCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }



    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }






    public LocalDateTime getUpdateDate() {
        return updateDate;
    }
    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }




   public String getUpdateBy() {
    return updateBy;
    }
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }



    public School(){}


    public School(String schoolName,String contactEmail,Integer contactPhone,String address,String city,String createdBy ){
        this.schoolName=schoolName;
        this.contactEmail=contactEmail;
        this.contactPhone=contactPhone;
        this.address=  address;
        this.city=city;
        this.createdBy=createdBy;
    }


    public School( long id,String address, String city, String contactEmail, Integer contactPhone, String createdBy, LocalDateTime createdDate, String schoolName, String updateBy, LocalDateTime updateDate) {
        this.id = id;
        this.address = address;
        this.city = city;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.createdBy = createdBy;
        this.createdDate = createdDate;
        this.schoolName = schoolName;
        this.updateBy = updateBy;
        this.updateDate = updateDate;
    }

}
