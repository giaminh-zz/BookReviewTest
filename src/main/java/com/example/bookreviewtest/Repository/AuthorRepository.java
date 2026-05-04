package com.example.bookreviewtest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookreviewtest.Entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    
}
