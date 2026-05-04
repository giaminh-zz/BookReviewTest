package com.example.bookreviewtest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookreviewtest.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}
