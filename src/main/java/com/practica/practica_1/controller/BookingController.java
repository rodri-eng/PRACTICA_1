package com.practica.practica_1.controller;

import com.practica.practica_1.dto.BookingRequestDTO;
import com.practica.practica_1.dto.BookingResponseDTO;
import com.practica.practica_1.service.BookingService;
import com.practica.practica_1.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    public BookingController(BookingService bookingService,  UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    @PostMapping
    private ResponseEntity<BookingResponseDTO> createBooking(BookingRequestDTO bookingRequestDTO) {}

}
