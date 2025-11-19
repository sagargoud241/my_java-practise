package com.sgr.learn.Requestmodel;

import com.sgr.learn.Entity.Book;
import jakarta.validation.constraints.NotBlank;

public class AddBookRequest {

    @NotBlank(message = "Book Name is Required")
    private String  bookName;

    @NotBlank(message = "Author Name is Required")
    private String author;

    @NotBlank(message = "Price is Required")
    private Integer price;

    @NotBlank(message = "Created is Required")
    private String createdBy;


    public AddBookRequest(){}

    public AddBookRequest( String bookName,String author,Integer price,String createdBy){
        this.bookName=bookName;
        this.author=author;
        this.price=price;
        this.createdBy=createdBy;

    }

    public String getBookName() {return bookName;}
    public void setBookName(String bookName){this.bookName=bookName;}

    public String getAuthor(){return author;}
    public void setAuthor(String author){this.author=author;}

    public Integer getPrice(){return price;}
    public void setPrice(Integer price){this.price=price;}

    public String getCreatedBy(){return createdBy;}
    public void setCreatedBy(String createdBy){this.createdBy=createdBy;}



    @Override
    public String toString() {
        return "AddBookRequest{" +
                ",bookName='"+bookName+'\'' +
                ",author='"+author+'\'' +
                ",price='"+price+'\'' +
                ",createdBy='"+createdBy+'\'' +
                '}';
    }
}
