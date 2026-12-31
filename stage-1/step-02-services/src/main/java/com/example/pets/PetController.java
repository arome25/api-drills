package com.example.pets;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/pets")
public class PetController {
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("")
    public ResponseEntity<List<Pet>> getAllPets() {
        return ResponseEntity.ok(this.petService.getAllPets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable UUID id) {
        Pet foundPet = petService.findById(id);
        if (foundPet == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(foundPet);
    }

    @PostMapping("")
    public ResponseEntity<Pet> createPet(@RequestBody CreatePetRequest pet) {
        Pet createdPet = this.petService.createPet(pet);
        URI uri = URI.create("/api/v1/pets/" + createdPet.id());
        return ResponseEntity.created(uri).body(createdPet);
    }
}
