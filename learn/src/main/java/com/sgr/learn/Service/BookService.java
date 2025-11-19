package com.sgr.learn.Service;

import com.sgr.learn.Entity.Book;

import com.sgr.learn.Requestmodel.AddBookRequest;
import com.sgr.learn.Requestmodel.UpdateBookRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface BookService {
    ApiResponse<Book> addBook(AddBookRequest request);

    ApiResponse<Book> updateBook(UpdateBookRequest request);

    ApiResponse<Book> getBookById(Long id);

    ApiResponse<Book> deleteBookById(Long id);

    ApiResponse<List<Book>> getAllBook();



}
