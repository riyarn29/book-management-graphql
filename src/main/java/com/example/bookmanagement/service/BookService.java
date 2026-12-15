package com.example.bookmanagement.service;

import com.example.bookmanagement.dto.BookInput;
import com.example.bookmanagement.dto.BookPageResponse;
import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.entity.Author;
import com.example.bookmanagement.repository.AuthorRepository;
import com.example.bookmanagement.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository) {

        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // CREATE BOOK
    public Book createBook(BookInput input) {

        Book book = new Book();

        Author author = authorRepository.findById(input.getAuthorId())
                .orElseThrow(() ->
                        new RuntimeException("Author not found"));

        book.setTitle(input.getTitle());
        book.setAuthor(author);
        book.setPrice(input.getPrice());
        book.setPages(input.getPages());

        return bookRepository.save(book);
    }

    // UPDATE BOOK
    public Book updateBook(Long id, BookInput input) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        Author author = authorRepository.findById(input.getAuthorId())
                .orElseThrow(() ->
                        new RuntimeException("Author not found"));

        book.setTitle(input.getTitle());
        book.setAuthor(author);
        book.setPrice(input.getPrice());
        book.setPages(input.getPages());

        return bookRepository.save(book);
    }

    // DELETE BOOK
    public Boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(
                    "Book not found with id: " + id
            );
        }

        bookRepository.deleteById(id);

        return true;
    }

    // PAGINATION + SORTING + FILTERING
    public BookPageResponse getBooks(
            int page,
            int size,
            String sortBy,
            String direction,
            String search) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Book> bookPage;

        if (search != null && !search.isBlank()) {

            bookPage = bookRepository
                    .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                            search,
                            search,
                            pageable
                    );

        } else {

            bookPage = bookRepository.findAll(pageable);
        }

        BookPageResponse response = new BookPageResponse();

        response.setContent(bookPage.getContent());
        response.setTotalElements(bookPage.getTotalElements());
        response.setTotalPages(bookPage.getTotalPages());
        response.setCurrentPage(bookPage.getNumber());
        response.setPageSize(bookPage.getSize());

        return response;
    }
}
