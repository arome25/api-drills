package com.example.pets;

import java.util.UUID;

public record Pet(UUID id, String name, String species) {
}
