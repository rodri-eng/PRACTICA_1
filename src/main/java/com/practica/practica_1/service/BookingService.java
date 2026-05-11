package com.practica.practica_1.service;

import com.practica.practica_1.dto.BookingRequestDTO;
import com.practica.practica_1.dto.BookingResponseDTO;
import com.practica.practica_1.model.Booking;
import com.practica.practica_1.repository.BookingRepository;
import com.practica.practica_1.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    public BookingService(BookingRepository bookingRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.modelMapper = new ModelMapper();
    }

    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequestDTO) {
        Booking booking = modelMapper.map(bookingRequestDTO, Booking.class);
    }
}
