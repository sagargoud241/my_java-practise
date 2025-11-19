package com.sgr.learn.Entity;

import com.sgr.learn.Requestmodel.UpdateBookRequest;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="book")
public class Book {
    public static void updateEntity(Book book, UpdateBookRequest request) {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getCreatedBY() {
        return createdBY;
    }

    public void setCreatedBY(String createdBY) {
        this.createdBY = createdBY;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name ="Id")
    private Long id;


    @Column(name="book_name",nullable = false)
    private String bookName;

    @Column(name="author",nullable = false)
    private String author;

    @Column(name="price",nullable = false)
    private Integer price;

    @Column(name="created_date")
    private LocalDateTime createdDate;

    @Column(name="created_by")
    private String createdBY;

    @Column(name="update_date")
    private LocalDateTime updateDate;

    @Column(name="update_by")
    private String updateBy;

    public Book() {}

  public Book(String bookName, String author, Integer price, String createdBy){
        this.bookName=bookName;
        this.author=author;
        this.price=price;
        this.createdBY=createdBy;
  }


//
    public Book(Long Id,String bookName,String author,Integer price, LocalDateTime createdDate,String createdBy,LocalDateTime updateDate, String updateBy){
        this.id=Id;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
        this.createdBY=createdBy;
        this.createdDate=createdDate;
        this.updateBy=updateBy;
        this.updateDate=updateDate;
    }

}
