package com.example.bookreviewtest.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookreviewtest.Entity.Author;
import com.example.bookreviewtest.Entity.Book;
import com.example.bookreviewtest.Repository.AuthorRepository;
import com.example.bookreviewtest.Repository.BookRepository;
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;

    public BookController(BookRepository bookRepo, AuthorRepository authorRepo) {
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
    }

    
    @GetMapping
    public List<Book> getAll() {
        return bookRepo.findAll();
    }


    @PostMapping
    public Book create(@RequestBody Book book) {
        Long authorId = book.getAuthor().getId();
        Author author = authorRepo.findById(authorId).orElseThrow();

        book.setAuthor(author);
        return bookRepo.save(book);
    }
}
