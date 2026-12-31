package com.example.pets;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PetRepository {
    Map<UUID, Pet> pets = new HashMap<>();

    public List<Pet> getAllPets() {
        return pets.values().stream().toList();
    }

    public Pet createPet(Pet pet) {
        pets.put(pet.id(), pet);
        return pet;
    }

    public Pet getPetById(UUID id) {
        return pets.get(id);
    }
}
