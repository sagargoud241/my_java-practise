package com.sgr.learn.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="hospital")
public class Hospital {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name="id")
    private Long id;


    @Column(name="hospital_Name",nullable = false)
    private String hospitalName;

    @Column(name="address",nullable = false )
    private String address;

    @Column(name="city",nullable = false)
    private String city;

    @Column(name="phone_Number",nullable = false,unique = true)
    private String phoneNumber;


    @Column(name="email",nullable = false,unique = true)
    private String email;

    @Column(name="created_date")
    private LocalDateTime createdDate;

    @Column(name="created_by")
    private String createdBY;

    @Column(name="update_date")
    private LocalDateTime updateDate;

    @Column(name="update_by")
    private String updateBy;



 /// /getter
    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getCreatedBY() {
        return createdBY;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public String getEmail() {
        return email;
    }

    public String getHospital_Name() {
        return hospitalName;
    }

    public Long getId() {
        return id;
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

    public void setCity(String city) {
        this.city = city;
    }

    public void setCreatedBY(String createdBY) {
        this.createdBY = createdBY;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Hospital(){}

    public Hospital(String hospitalName,String address,String city,String phoneNumber,String email,String createdBY){
        this.address = address;
        this.city = city;
        this.createdBY = createdBY;
        this.email = email;
        this.hospitalName = hospitalName;
        this.phoneNumber = phoneNumber;

    }

    public Hospital(String address, String city, String createdBY, LocalDateTime createdDate, String email, String hospitalName, Long id, String phoneNumber, String updateBy, LocalDateTime updateDate) {
        this.address = address;
        this.city = city;
        this.createdBY = createdBY;
        this.createdDate = createdDate;
        this.email = email;
        this.hospitalName = hospitalName;
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
        this.updateDate = updateDate;
    }
}
