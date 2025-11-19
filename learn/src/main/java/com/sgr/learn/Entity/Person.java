package com.sgr.learn.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
  @Table(name="person")

  public class Person {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)

      @Column(name = "id")
      private Long id;

      @Column(name = "first_Name", nullable = false)
      private String firstName;

      @Column(name = "middle_Name")
      private String middleName;

      @Column(name = "last_Name", nullable = false)
      private String lastName;

      @Column(name = "address", nullable = false)
      private String address;

      @Column(name = "city", nullable = false)
      private String city;

      @Column(name = "phone_Number", nullable = false, unique = true)
      private String phoneNumber;

      @Column(name = "email", nullable = false, unique = true)
      private String email;

      @Column(name="created_Date")
      private LocalDateTime createdDate;

      @Column(name = "created_By")
      private String createdBy;

      @Column(name="update_Date")
      private LocalDateTime updateDate;

      @Column(name = "update_By")
      private String updateBy;



    //getter


    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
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

    public String getFirstName() {
        return firstName;
    }

    public Long getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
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

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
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

    public Person(){}

    public Person(String address, String city, String createdBy, String email, String firstName, String lastName, String middleName, String phoneNumber) {
        this.address = address;
        this.city = city;
        this.createdBy = createdBy;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.phoneNumber = phoneNumber;

    }

    public Person(String address, String city, String createdBy, LocalDateTime createdDate, String email, String firstName, Long id, String lastName, String middleName, String phoneNumber, String updateBy, LocalDateTime updateDate) {
        this.address = address;
        this.city = city;
        this.createdBy = createdBy;
        this.createdDate = createdDate;
        this.email = email;
        this.firstName = firstName;
        this.id = id;
        this.lastName = lastName;
        this.middleName = middleName;
        this.phoneNumber = phoneNumber;
        this.updateBy = updateBy;
        this.updateDate = updateDate;
    }

}





