package com.practica.practica_1.service;

import com.practica.practica_1.dto.LoginRequestDTO;
import com.practica.practica_1.dto.LoginResponseDTO;
import com.practica.practica_1.dto.UserRequestDTO;
import com.practica.practica_1.dto.UserResponseDTO;
import com.practica.practica_1.model.User;
import com.practica.practica_1.repository.UserRepository;
import com.practica.practica_1.security.JwtService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.modelMapper = new ModelMapper();
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponseDTO registerUser(UserRequestDTO user) {
        User user_registered = modelMapper.map(user, User.class);
        user_registered.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user_registered);
        return modelMapper.map(user_registered, UserResponseDTO.class);
    }

    public LoginResponseDTO loginUser(LoginRequestDTO loginRequest) {
        User loggedUser = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        if (!passwordEncoder.matches(loginRequest.getPassword(), loggedUser.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtService.generateToken(loggedUser);

        LoginResponseDTO response = modelMapper.map(loggedUser, LoginResponseDTO.class);
        response.setToken(token);

        return response;
    }
}
