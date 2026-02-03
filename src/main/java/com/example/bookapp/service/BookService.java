package com.example.bookapp.service;

import com.example.bookapp.exception.ResourceNotFoundException;
import com.example.bookapp.model.Book;
import com.example.bookapp.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BookService {

    @Autowired
    public BookRepository bookRepository;
    public Book createABookInDb(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookByIdInDb(long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("book is not found with the Id: " + id));
    }
}
