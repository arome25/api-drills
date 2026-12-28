package com.example.gym_classes;

import com.example.gym_classes.dto.GymClassCreationDTO;
import com.example.gym_classes.dto.GymClassDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/classes")
public class GymClassController {
    private final GymClassService gymClassService;

    public GymClassController(GymClassService gymClassService) {
        this.gymClassService = gymClassService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<GymClassDTO> getGymClassById(@PathVariable UUID id) {
        GymClassDTO gymClassDTO = this.gymClassService.getGymClassById(id);
        if (gymClassDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(gymClassDTO);
    }

    @GetMapping("")
    public ResponseEntity<List<GymClassDTO>> getAllGymClasses() {
        return ResponseEntity.ok(this.gymClassService.getAllGymClasses());
    }

    @PostMapping("")
    public ResponseEntity<GymClassDTO> createGymClass(@RequestBody GymClassCreationDTO gymClassCreationDTO) throws URISyntaxException {
        GymClassDTO gymClassDTO = this.gymClassService.createGymClass(gymClassCreationDTO);
        URI uri = new URI("/api/v1/classes/" + gymClassDTO.id());
        return ResponseEntity.created(uri).body(gymClassDTO);
    }
}
