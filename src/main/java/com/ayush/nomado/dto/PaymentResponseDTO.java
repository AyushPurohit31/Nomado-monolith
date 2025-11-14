package com.ayush.nomado.dto;

import java.time.LocalDateTime;

public class PaymentResponseDTO {
    public Long paymentId;
    public BookingResponseDTO booking;
    public double amount;
    public String status;
    public LocalDateTime paymentDate;
}

