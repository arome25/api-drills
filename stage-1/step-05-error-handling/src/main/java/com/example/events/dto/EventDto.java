package com.example.events.dto;

import java.time.LocalDate;
import java.util.UUID;

public record EventDto(UUID id, String name, String location, LocalDate date, Integer capacity) {
}
