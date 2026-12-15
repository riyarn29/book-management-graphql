package com.example.bookmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookInput {

    private String title;
    private Long authorId;
    private Double price;
    private Integer pages;

}