package com.example.events.model;

import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

public record Event(UUID id, String name, String location, Date date, Integer capacity, Instant createdAt) {}
