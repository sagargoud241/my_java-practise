package com.sgr.learn.mapper;
import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Requestmodel.AddBookRequest;
import com.sgr.learn.Requestmodel.UpdateBookRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;


public  class BookMapper {
    public static Book toEntity(AddBookRequest request) {
        return new Book(
                request.getBookName(),
                request.getAuthor(),
                request.getPrice(),
                request.getCreatedBy()
        );
    }
    public static Book updateBook(Book book, UpdateBookRequest request){
        book.setBookName(request.getBookName());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setUpdateBy(request.getUpdateBy());
        return book;
    }
}
