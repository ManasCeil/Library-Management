package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

    // Custom query performing INNER JOIN between book, author, category
    @Query("SELECT b FROM Book b " +
            "JOIN FETCH b.author a " +
            "JOIN FETCH b.category c")
    List<Book> findAllWithAuthorAndCategory();
}
