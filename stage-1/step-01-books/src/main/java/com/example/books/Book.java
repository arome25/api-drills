package com.example.books;

import java.util.UUID;

public record Book(UUID id, String title, String author) {
    public Book {
        if (id == null) id = UUID.randomUUID();
    }
}
