package com.practica.practica_1.dto;

public class LoginResponseDTO {

    private String token;

    private Integer expiresIn = 8000000;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, Integer expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Integer expiresIn) {
        this.expiresIn = expiresIn;
    }
}
