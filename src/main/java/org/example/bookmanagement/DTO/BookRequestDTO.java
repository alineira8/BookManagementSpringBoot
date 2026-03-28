package org.example.bookmanagement.DTO;

import lombok.Data;

@Data
public class BookRequestDTO {
    private String title;
    private String author;
    private String genre;
}