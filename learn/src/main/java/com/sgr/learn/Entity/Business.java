package com.sgr.learn.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="business")
public class Business {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name ="id")
    private Long id;

    @Column(name="business_Name",nullable = false)
    private String businessName;

    @Column(name="business_type",nullable = false)
    private String businessType;

    @Column(name="industry",nullable = false)
    private String industry;

    @Column(name="address",nullable = false)
    private String address;

    @Column(name="email",nullable = false,unique = true)
    private String email;

    @Column(name="phone_Number",nullable = false,unique = true)
    private String phoneNumber;

    @Column(name="created_date")
    private LocalDateTime createdDate;

    @Column(name="created_by")
    private String createdBy;

    @Column(name="update_date")
    private LocalDateTime updateDate;

    @Column(name="update_by")
    private String updateBy;


    //getter

    public String getAddress() {
        return address;
    }

    public String getBusinessName() {
        return businessName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

    public String getIndustry() {
        return industry;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }


    //setter


    public void setAddress(String address) {
        this.address = address;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }


    public Business(){}

    public Business(String address, String businessName, String businessType, String createdBy, String email, String industry, String phoneNumber) {
        this.address = address;
        this.businessName = businessName;
        this.businessType = businessType;
        this.createdBy = createdBy;
        this.email = email;
        this.industry = industry;
        this.phoneNumber = phoneNumber;
    }

    public Business(String address, String businessName, String businessType, String createdBy, LocalDateTime createdDate, String email, Long id, String industry, String phoneNumber, String updateBy, LocalDateTime updateDate) {
        this.address = address;
        this.businessName = businessName;
        this.businessType = businessType;
        this.createdBy = createdBy;
        this.createdDate = createdDate;
        this.email = email;
        this.id = id;
        this.industry = industry;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
        this.updateDate = updateDate;
    }
}
