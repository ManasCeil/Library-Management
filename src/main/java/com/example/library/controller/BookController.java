package com.example.library.controller;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.BookService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookController(BookService bookService,
                          AuthorRepository authorRepository,
                          CategoryRepository categoryRepository) {
        this.bookService = bookService;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }

    //  list
    @GetMapping
    public String listBooks(Model model,
                            @RequestParam(value = "error", required = false) String error) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        model.addAttribute("errorMessage", error);
        return "books/list"; // /WEB-INF/jsp/books/list.jsp
    }

    // add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "books/add";
    }

    // form submission
    @PostMapping("/save")
    public String saveBook(@RequestParam String title,
                           @RequestParam Integer authorId,
                           @RequestParam Integer categoryId,
                           @RequestParam(required = false) String publishedDate,
                           @RequestParam(required = false) String isbn,
                           Model model) {
        try {
            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new RuntimeException("Invalid author"));
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Invalid category"));

            Book book = new Book();
            book.setTitle(title);
            book.setAuthor(author);
            book.setCategory(category);

            if (publishedDate != null && !publishedDate.isBlank()) {
                try {
                    book.setPublishedDate(LocalDate.parse(publishedDate));
                } catch (DateTimeParseException e) {
                    // ignore or handle as needed
                }
            }

            book.setIsbn(isbn);

            bookService.saveBook(book);
            return "redirect:/books";

        } catch (RuntimeException ex) {
            // Handle integrity problems gracefully
            model.addAttribute("errorMessage", "Error saving book: " + ex.getMessage());
            model.addAttribute("authors", authorRepository.findAll());
            model.addAttribute("categories", categoryRepository.findAll());
            return "books/add";
        }
    }

    // UPDATE: show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "books/edit";
    }

    // UPDATE
    @PostMapping("/update")
    public String updateBook(@RequestParam Integer id,
                             @RequestParam String title,
                             @RequestParam Integer authorId,
                             @RequestParam Integer categoryId,
                             @RequestParam(required = false) String publishedDate,
                             @RequestParam(required = false) String isbn,
                             Model model) {
        try {
            Book book = bookService.getBookById(id);
            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new RuntimeException("Invalid author"));
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Invalid category"));

            book.setTitle(title);
            book.setAuthor(author);
            book.setCategory(category);

            if (publishedDate != null && !publishedDate.isBlank()) {
                try {
                    book.setPublishedDate(LocalDate.parse(publishedDate));
                } catch (DateTimeParseException e) {
                    // ignore or handle
                }
            } else {
                book.setPublishedDate(null);
            }

            book.setIsbn(isbn);

            bookService.saveBook(book);
            return "redirect:/books";

        } catch (RuntimeException ex) {
            model.addAttribute("errorMessage", "Error updating book: " + ex.getMessage());
            model.addAttribute("authors", authorRepository.findAll());
            model.addAttribute("categories", categoryRepository.findAll());
            return "books/edit";
        }
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
