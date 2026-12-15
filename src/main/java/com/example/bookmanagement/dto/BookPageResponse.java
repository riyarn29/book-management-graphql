package com.example.bookmanagement.dto;

import com.example.bookmanagement.entity.Book;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookPageResponse {

    private List<Book> content;
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int pageSize;


}
