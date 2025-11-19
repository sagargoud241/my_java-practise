package com.sgr.learn.Requestmodel;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;

public class UpdateBookRequest {

    @NotBlank(message = "Id is Required")
    private Long id;

    @NotBlank(message = "Book Name is Required")
    private String bookName;

    @NotBlank(message = "Author Name is Required")
    private String author;

    @NotBlank(message = "price is Required")
    private Integer price;

    @NotBlank(message = "UpdateBy is Required")
    private String updateBy;

    public UpdateBookRequest(Long id,String author, String bookName, Integer price, String updateBy) {
        this.id=id;
        this.author = author;
        this.bookName = bookName;
        this.price = price;
        this.updateBy = updateBy;
    }



    public @NotBlank(message = "Id is Required") Long getId() {return id;}
    public void setId(@NotBlank(message = "Id is Required") Long id) {this.id = id;}


    public @NotBlank(message = "Book Name is Required") String getBookName() {
        return bookName;
    }
    public void setBookName(@NotBlank(message = "Book Name is Required") String bookName) {
        this.bookName = bookName;
    }


    public @NotBlank(message = "Author Name is Required") String getAuthor() {
        return author;
    }
    public void setAuthor(@NotBlank(message = "Author Name is Required") String author) {
        this.author = author;
    }



    public @NotBlank(message = "price is Required") Integer  getPrice() {return price;}
    public void setPrice(@NotBlank(message = "price is Required") Integer price) {this.price = price;}


    public @NotBlank(message = "UpdateBy is Required") String getUpdateBy() {
        return updateBy;
    }
    public void setUpdateBy(@NotBlank(message = "UpdateBy is Required") String updateBy) {
        this.updateBy = updateBy;
    }



    @Override
    public String toString() {
        return "UpdateBookRequest{" +
                ",id'"+ id + '\'' +
                ",BookName'"+ bookName + '\'' +
                ",Author'"+ author + '\'' +
                ",price'"+ price + '\'' +
                ",updateBy='"+updateBy+'\'' +
                '}';
    }



}
