package com.ayush.nomado.dto;

import com.ayush.nomado.enums.VehicleStatus;
import java.util.List;

public class VehicleResponseDTO {
    public Long vehicleId;
    public String brand;
    public String model;
    public double rentPerHour;
    public VehicleStatus status;
    public String registrationNumber;
    public String imageUrl;
    public List<BookingResponseDTO> bookings;
}
