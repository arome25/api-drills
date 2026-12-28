package com.example.gym_classes.model;

import java.time.Instant;
import java.util.UUID;

public record GymClass(UUID id, String name, String instructor, Integer capacity, Instant createdAt) {
}
