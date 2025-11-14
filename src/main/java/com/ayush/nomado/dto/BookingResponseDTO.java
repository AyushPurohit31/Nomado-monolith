package com.ayush.nomado.dto;

import com.ayush.nomado.enums.BookingStatus;
import java.time.LocalDateTime;

public class BookingResponseDTO {
    public Long bookingId;
    public UserResponseDTO user;
    public VehicleResponseDTO vehicle;
    public PaymentResponseDTO payment;
    public LocalDateTime startTime;
    public LocalDateTime endTime;
    public double totalPrice;
    public BookingStatus status;
}

