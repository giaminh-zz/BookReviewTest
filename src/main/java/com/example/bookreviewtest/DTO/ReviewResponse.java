package com.example.bookreviewtest.DTO;

public class ReviewResponse {
    private Long id;
    private String book;
    private String author;
    private String review;

    public ReviewResponse(Long id, String book, String author, String review) {
        this.id = id;
        this.book = book;
        this.author = author;
        this.review = review;
    }

    public Long getId() {
        return id;
    }

    public String getBook() {
        return book;
    }

    public String getAuthor() {
        return author;
    }

    public String getReview() {
        return review;
    }
}
