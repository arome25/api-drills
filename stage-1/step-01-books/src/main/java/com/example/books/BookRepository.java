package com.example.books;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public Optional<Book> getBookById(UUID id) {
        return books.stream()
                .filter(book -> book.id().equals(id))
                .findFirst();
    }
}
