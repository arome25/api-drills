package com.example.pets;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> getAllPets() {
        return this.petRepository.getAllPets();
    }

    public Pet findById(UUID id) {
        return this.petRepository.getPetById(id);
    }

    public Pet createPet(CreatePetRequest createPetRequest) {
        UUID petId = UUID.randomUUID();
        Pet pet = new Pet(petId, createPetRequest.name(), createPetRequest.species());
        return this.petRepository.createPet(pet);
    }
}
