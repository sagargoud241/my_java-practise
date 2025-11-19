package com.sgr.learn.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="house")
public class House {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    @Column(name="Id")
    private Long id;

    @Column(name="house_name",nullable = false)
    private String houseName;

    @Column(name="address",nullable = false)
    private String address;

    @Column(name="country",nullable = false)
    private String country;

    @Column(name="email",nullable = false,unique = true)
    private String email;

    @Column(name="phone_number",nullable = false,unique = true)
    private Integer phoneNumber;

    @Column(name="created_date")
    private LocalDateTime createdDate;

    @Column(name="created_by")
    private String createdBY;

    @Column(name="update_date")
    private LocalDateTime updateDate;

    @Column(name="update_by")
    private String updateBy;




/// //getter
    public String getAddress() {
        return address;
    }

    public String getCountry() {
        return country;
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

    public String getHouseName() {
        return houseName;
    }

    public Long getId() {
        return id;
    }

    public Integer getPhoneNumber() {
        return phoneNumber;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }




    /// //Setter

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCountry(String country) {
        this.country = country;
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

    public void setHouseName(String houseName) {
        this.houseName = houseName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPhoneNumber(Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }






    public House(){}

    public House (String houseName, String address,String country,String email,Integer phoneNumber,String createdBY){
        this.houseName=houseName;
        this.address=address;
        this.country=country;
        this.email=email;
        this.phoneNumber=phoneNumber;
        this.createdBY=createdBY;
    }

    public House (String address, String country, String createdBY, LocalDateTime createdDate, String email, String houseName, Long id, Integer phoneNumber, String updateBy, LocalDateTime updateDate) {
        this.address = address;
        this.country = country;
        this.createdBY = createdBY;
        this.createdDate = createdDate;
        this.email = email;
        this.houseName = houseName;
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
        this.updateDate = updateDate;
    }

}
