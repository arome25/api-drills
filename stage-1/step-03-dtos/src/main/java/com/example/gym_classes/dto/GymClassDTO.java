package com.example.gym_classes.dto;

import java.util.UUID;

public record GymClassDTO(UUID id, String name, String instructor, Integer capacity) {
}
