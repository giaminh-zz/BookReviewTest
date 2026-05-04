package com.example.bookreviewtest.Controller;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookreviewtest.DTO.AuthorResponse;
import com.example.bookreviewtest.Entity.Author;
import com.example.bookreviewtest.Repository.AuthorRepository;

@RestController
@RequestMapping("/api/authors") 
public class AuthorController {
    private final AuthorRepository repo;

    public AuthorController(AuthorRepository repo) {
        this.repo = repo;
    }
    @GetMapping
     public List<AuthorResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(a -> new AuthorResponse(
                        a.getId(),
                        a.getName(),
                        a.getBooks() == null ? 0 : a.getBooks().size()
                ))
                .toList();
    }

    @PostMapping
    public Author create(@RequestBody Author author) {
        return repo.save(author);
    }
}
