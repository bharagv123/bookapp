package com.example.bookapp.controller;

import com.example.bookapp.model.Book;
import com.example.bookapp.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    @Autowired
    public BookService bookService;

    @PostMapping("/")
    public Book createABook(@RequestBody Book book){
        return bookService.createABookInDb(book);
    }

    @GetMapping("{id}")
    public ResponseEntity<Book> getBookById(@PathVariable long id){
        Book book = bookService.getBookByIdInDb(id);
        return ResponseEntity.ok(book);
    }
}
