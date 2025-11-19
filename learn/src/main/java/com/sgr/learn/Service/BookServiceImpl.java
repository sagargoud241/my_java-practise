package com.sgr.learn.Service;

import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Repositories.BookRepository;
import com.sgr.learn.Requestmodel.AddBookRequest;
import com.sgr.learn.Requestmodel.UpdateBookRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.BookMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public ApiResponse<Book> addBook(AddBookRequest request) {
        //Book book=new Book();
        //book.setBookName(request.getBookName());
        Book book = BookMapper.toEntity(request);
        bookRepository.save(book);
        return ApiResponse.success(book, "Added successfully");
    }


    //    private final BookRepository bookRepository;
//
//    public BookServiceImpl(BookRepository bookRepository)
//    {this.bookRepository=bookRepository;}
//     }
//
//    public  ApiResponse<Book> AddBook(AddBookRequest request){
//    Book book= BookMapper.toEntity(request);
//    book.save(book);
//    return  ApiResponse.success( book,"Added successfully");
//}
    public ApiResponse<Book> updateBook(UpdateBookRequest request) {
        Optional<Book> existing = bookRepository.findById(request.getId());
        if (existing.isEmpty()) {
            return ApiResponse.failure("Book not found");
        }

        Book book = existing.get();
       // book= BookMapper.updateBook(book,request);
        book.setBookName(request.getBookName());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setUpdateBy(request.getUpdateBy());
        book.setUpdateDate(LocalDateTime.now());
        bookRepository.save(book);
        return ApiResponse.success(book, "Updated successfully");
    }

    @Override
    public ApiResponse<Book> getBookById(Long id) {
        Optional<Book> existing = bookRepository.findById(id);
        if (existing.isEmpty()) {
            return ApiResponse.failure("Book not found");
        }
        return ApiResponse.success(existing.get(), "Fetch successfully");
    }

    @Override
    public ApiResponse<Book> deleteBookById(Long id) {
        Optional<Book> optional = bookRepository.findById(id);
        if (optional.isEmpty()) {
            return  ApiResponse.failure("Book not found with ID: " + id);
        }
        Book book = optional.get();
        bookRepository.delete(book);
        return  ApiResponse.success(null, "deleted success");

    }






    @Override
    public ApiResponse<List<Book>> getAllBook() {
        List<Book> book = bookRepository.findAll();
        //return  ApiResponse.success((book);
        return  ApiResponse.success(book, "success");
    }


}










