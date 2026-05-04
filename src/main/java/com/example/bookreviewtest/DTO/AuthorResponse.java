package com.example.bookreviewtest.DTO;

public class AuthorResponse {
     private Long id;
    private String name;
    private int totalBooks;

    public AuthorResponse(Long id, String name, int totalBooks) {
        this.id = id;
        this.name = name;
        this.totalBooks = totalBooks;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getTotalBooks() { return totalBooks; }
}
