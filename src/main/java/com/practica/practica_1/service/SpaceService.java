package com.practica.practica_1.service;

import com.practica.practica_1.dto.SpaceRequestDTO;
import com.practica.practica_1.dto.SpaceResponseDTO;
import com.practica.practica_1.model.Space;
import com.practica.practica_1.repository.SpaceRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SpaceService {

    private final SpaceRepository spaceRepository;
    private final ModelMapper modelMapper;
    public SpaceService(SpaceRepository spaceRepository) {
        this.spaceRepository = spaceRepository;
        this.modelMapper = new ModelMapper();
    }

    public SpaceResponseDTO createSpace(SpaceRequestDTO spaceRequestDTO) {
        Space space = modelMapper.map(spaceRequestDTO, Space.class);
        spaceRepository.save(space);
        return modelMapper.map(space, SpaceResponseDTO.class);
    }

    public Page<SpaceResponseDTO> getAllSpaces(Pageable pageable) {
        Page<Space> spaces = spaceRepository.findAll(pageable);
        return spaces.map(space -> modelMapper.map(space, SpaceResponseDTO.class));
    }
}
