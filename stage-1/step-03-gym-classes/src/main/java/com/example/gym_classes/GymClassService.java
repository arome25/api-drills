package com.example.gym_classes;

import com.example.gym_classes.dataModel.GymClassCreationDTO;
import com.example.gym_classes.dataModel.GymClassDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GymClassService {
    private final GymClassRepository gymClassRepository;

    public GymClassService(GymClassRepository gymClassRepository) {
        this.gymClassRepository = gymClassRepository;
    }

    public Optional<GymClassDTO> getGymClassById(UUID id) {
        return this.gymClassRepository.getGymClassById(id);
    }

    public List<GymClassDTO> getAllGymClasses() {
        return this.gymClassRepository.getAllGymClasses();
    }

    public GymClassDTO createGymClass(GymClassCreationDTO gymClassCreationDTO) {
        return this.gymClassRepository.createGymClass(gymClassCreationDTO);
    }
}
