package com.ayush.nomado.service;

import com.ayush.nomado.dto.BookingRequestDTO;
import com.ayush.nomado.dto.BookingResponseDTO;
import com.ayush.nomado.enums.BookingStatus;
import java.util.List;
import java.util.Optional;

public interface IBookingService {
    BookingResponseDTO createBooking(BookingRequestDTO dto);
    Optional<BookingResponseDTO> getBookingById(Long id);
    List<BookingResponseDTO> getAllBookings();
    BookingResponseDTO updateBookingStatus(Long id, BookingStatus status);
    BookingResponseDTO cancelBooking(Long id);
    BookingResponseDTO completeBooking(Long id);
}
