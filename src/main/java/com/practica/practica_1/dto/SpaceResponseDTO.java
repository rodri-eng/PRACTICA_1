package com.practica.practica_1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class SpaceResponseDTO {

    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    @Min(1)
    private Integer capacity;

    @NotBlank
    private String type;

    @NotBlank
    private String status = "AVAILABLE";

    public SpaceResponseDTO() {
    }

    public SpaceResponseDTO(Long id, String name, String location, Integer capacity, String type, String status) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.type = type;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
