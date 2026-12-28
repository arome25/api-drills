package com.example.gym_classes.dataModel;

import java.util.UUID;

public record GymClassDTO(UUID id, String name, String instructor, Integer capacity) {
}
