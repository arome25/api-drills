package com.example.gym_classes;

import com.example.gym_classes.dto.GymClassCreationDTO;
import com.example.gym_classes.dto.GymClassDTO;
import com.example.gym_classes.mapper.DtoMapper;
import com.example.gym_classes.model.GymClass;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GymClassService {
    private final GymClassRepository gymClassRepository;

    public GymClassService(GymClassRepository gymClassRepository) {
        this.gymClassRepository = gymClassRepository;
    }

    public GymClassDTO getGymClassById(UUID id) {
        Optional<GymClass> optionalGymClass = this.gymClassRepository.getGymClassById(id);
        GymClass gymClass;
        if (optionalGymClass.isPresent()) {
            gymClass = optionalGymClass.get();
            return DtoMapper.toGymClassDto(gymClass);
        }
        return null;
    }

    public List<GymClassDTO> getAllGymClasses() {
        List<GymClass> gymClassList = this.gymClassRepository.getAllGymClasses();
        return gymClassList.stream()
                .map(DtoMapper::toGymClassDto)
                .toList();
    }

    public GymClassDTO createGymClass(GymClassCreationDTO gymClassCreationDTO) {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();
        GymClass gymClass = DtoMapper.toGymClass(gymClassCreationDTO, id, createdAt);
        this.gymClassRepository.createGymClass(gymClass);
        return DtoMapper.toGymClassDto(gymClass);
    }
}
