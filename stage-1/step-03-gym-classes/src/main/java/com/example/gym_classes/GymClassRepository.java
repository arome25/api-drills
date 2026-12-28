package com.example.gym_classes;

import com.example.gym_classes.dataModel.GymClass;
import com.example.gym_classes.dataModel.GymClassCreationDTO;
import com.example.gym_classes.dataModel.GymClassDTO;
import com.example.gym_classes.utils.DtoMapper;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class GymClassRepository {
    private final Map<UUID, GymClass> map = new HashMap<>();

    public Optional<GymClassDTO> getGymClassById(UUID id) {
        GymClass gymClass = map.get(id);
        return Optional.ofNullable(DtoMapper.toGymClassDto(gymClass));
    }

    public List<GymClassDTO> getAllGymClasses() {
        return map.values()
                .stream()
                .map(DtoMapper::toGymClassDto)
                .toList();
    }

    public GymClassDTO createGymClass(GymClassCreationDTO gymClassCreationDTO) {
        GymClass gymClass = DtoMapper.toGymClass(gymClassCreationDTO);
        map.put(gymClass.id(), gymClass);
        return DtoMapper.toGymClassDto(gymClass);
    }
}
