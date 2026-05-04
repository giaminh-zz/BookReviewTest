package com.example.bookreviewtest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookreviewtest.Entity.Review;

public interface ReivewRepository extends JpaRepository<Review, Long>{
    
}
