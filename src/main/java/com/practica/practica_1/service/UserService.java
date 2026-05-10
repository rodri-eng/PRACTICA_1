package com.practica.practica_1.service;

import com.practica.practica_1.dto.UserRequestDTO;
import com.practica.practica_1.dto.UserResponseDTO;
import com.practica.practica_1.model.User;
import com.practica.practica_1.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.modelMapper = new ModelMapper();
    }

    public UserResponseDTO registerUser(UserRequestDTO user) {
        User user_registered = modelMapper.map(user, User.class);
        userRepository.save(user_registered);
        return modelMapper.map(user_registered, UserResponseDTO.class);
    }
}
