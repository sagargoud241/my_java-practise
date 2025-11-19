package com.sgr.learn.Controllers;
import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.Student;
import com.sgr.learn.Requestmodel.AddBookRequest;
import com.sgr.learn.Requestmodel.UpdateBookRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse<Book>>AddBook( @Valid @RequestBody AddBookRequest request){
        return ResponseEntity.ok(bookService.addBook(request));
    }

    @PutMapping()
    public ResponseEntity<ApiResponse<Book>>UpdateBook(@Valid @RequestBody UpdateBookRequest request) {
        return ResponseEntity.ok(bookService.updateBook(request));

    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>>deleteBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookService.deleteBookById(id));
    }
    @GetMapping()
    public ResponseEntity<ApiResponse<List<Book>>> getAllBook() {
        return ResponseEntity.ok(bookService.getAllBook());

    }

}
