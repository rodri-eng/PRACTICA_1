package com.practica.practica_1.controller;

import com.practica.practica_1.dto.SpaceRequestDTO;
import com.practica.practica_1.dto.SpaceResponseDTO;
import com.practica.practica_1.service.SpaceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spaces")
public class SpaceController {

    private final SpaceService spaceService;
    public SpaceController(SpaceService spaceService) {
        this.spaceService = spaceService;
    }

    @PostMapping
    public ResponseEntity<SpaceResponseDTO> createSpace(@Valid  @RequestBody SpaceRequestDTO spaceRequestDTO) {
        return ResponseEntity.ok(spaceService.createSpace(spaceRequestDTO));
    }

    @GetMapping
    public ResponseEntity<Page<SpaceResponseDTO>> findAllSpace(@RequestParam(required = false) String materia, @PageableDefault(size=10, page=0) Pageable pageable) {
        return ResponseEntity.ok(spaceService.getAllSpaces(pageable));
    }
}
