package com.example.bookreviewtest.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookreviewtest.DTO.ReviewRequest;
import com.example.bookreviewtest.DTO.ReviewResponse;
import com.example.bookreviewtest.Entity.Book;
import com.example.bookreviewtest.Entity.Review;
import com.example.bookreviewtest.Repository.BookRepository;
import com.example.bookreviewtest.Repository.ReivewRepository;

@RestController
@RequestMapping("/api/reviews") 
public class ReviewController {
      private final ReivewRepository reviewRepo;
    private final BookRepository bookRepo;

   public ReviewController(ReivewRepository reviewRepo, BookRepository bookRepo) {
    this.reviewRepo = reviewRepo;
    this.bookRepo = bookRepo;
}  
    @PostMapping
   public Review create(@RequestBody ReviewRequest request) {

        
        Book book = bookRepo.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        
        Review review = new Review();
        review.setContent(request.getContent());
        review.setBook(book);

        return reviewRepo.save(review);
    }
    @GetMapping
    public List<ReviewResponse> getAll() {

        return reviewRepo.findAll()
                .stream()
                .map(r -> new ReviewResponse(
                        r.getId(),
                        r.getBook().getTitle(),            
                        r.getBook().getAuthor().getName(), 
                        r.getContent()                     
                ))
                .toList();
    }
}
