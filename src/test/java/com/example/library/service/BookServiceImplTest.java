package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void getAllBooks_returnsList() {
        Book b1 = new Book();
        b1.setId(1);
        b1.setTitle("Test Book 1");

        Book b2 = new Book();
        b2.setId(2);
        b2.setTitle("Test Book 2");

        when(bookRepository.findAllWithAuthorAndCategory())
                .thenReturn(Arrays.asList(b1, b2));

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAllWithAuthorAndCategory();
    }

    @Test
    void getBookById_whenExists_returnsBook() {
        Book b = new Book();
        b.setId(10);
        b.setTitle("Existing");

        when(bookRepository.findById(10))
                .thenReturn(Optional.of(b));

        Book result = bookService.getBookById(10);

        assertNotNull(result);
        assertEquals(10, result.getId());
        verify(bookRepository, times(1)).findById(10);
    }

    @Test
    void saveBook_callsRepositorySave() {
        Book b = new Book();
        b.setTitle("New Book");

        when(bookRepository.save(ArgumentMatchers.any(Book.class)))
                .thenReturn(b);

        Book saved = bookService.saveBook(b);

        assertNotNull(saved);
        verify(bookRepository, times(1)).save(b);
    }
}

