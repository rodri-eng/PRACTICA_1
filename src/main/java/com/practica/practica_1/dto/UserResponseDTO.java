package com.practica.practica_1.dto;

import jakarta.validation.constraints.NotBlank;

public class UserResponseDTO {

    private Long id;

    @NotBlank
    private String username;

    @NotBlank
    private String email;

    public UserResponseDTO() {
    }

    public UserResponseDTO(Long id, String username, String email, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
