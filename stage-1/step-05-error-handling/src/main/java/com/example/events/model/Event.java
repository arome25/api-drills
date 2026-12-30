package com.example.events.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record Event(UUID id, String name, String location, LocalDate date, Integer capacity, Instant createdAt) {
}
