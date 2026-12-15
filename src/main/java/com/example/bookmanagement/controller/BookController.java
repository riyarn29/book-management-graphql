package com.example.bookmanagement.controller;

import com.example.bookmanagement.dto.BookInput;
import com.example.bookmanagement.dto.BookPageResponse;
import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.service.BookService;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Fetch all books
    @QueryMapping
    public List<Book> allBooks() {
        return bookService.getAllBooks();
    }

    // Fetch book by ID
    @QueryMapping
    public Book getBook(@Argument Long id) {
        return bookService.getBookById(id).orElse(null);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @MutationMapping
    public Book createBook(@Argument BookInput book) {
        return bookService.createBook(book);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @MutationMapping
    public Book updateBook(
            @Argument Long id,
            @Argument BookInput book) {

        return bookService.updateBook(id, book);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @MutationMapping
    public Boolean deleteBook(@Argument Long id) {
        return bookService.deleteBook(id);
    }

    @QueryMapping
    public BookPageResponse books(
            @Argument int page,
            @Argument int size,
            @Argument String sortBy,
            @Argument String direction,
            @Argument String search) {

        return bookService.getBooks(
                page, size, sortBy, direction, search
        );
    }
}