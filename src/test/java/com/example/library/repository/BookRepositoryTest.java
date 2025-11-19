package com.example.library.repository;

import com.example.library.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void findAllWithAuthorAndCategory_returnsJoinedData() {
        List<Book> books = bookRepository.findAllWithAuthorAndCategory();
        assertNotNull(books);
        assertTrue(books.size() > 0);

        Book first = books.get(0);
        assertNotNull(first.getAuthor());
        assertNotNull(first.getCategory());
    }
}
