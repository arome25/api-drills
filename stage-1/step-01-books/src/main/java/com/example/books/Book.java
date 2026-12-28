package com.example.books;

import java.util.UUID;

public record Book(UUID id, String title, String author) {}
