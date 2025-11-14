package com.ayush.nomado.dto;

import java.time.LocalDateTime;

public class BookingRequestDTO {
    public Long userId;
    public Long vehicleId;
    public LocalDateTime startTime;
    public LocalDateTime endTime;
    public double totalPrice;
}

