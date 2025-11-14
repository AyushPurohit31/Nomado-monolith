package com.ayush.nomado.dto;

import com.ayush.nomado.entity.Location;
import com.ayush.nomado.enums.VehicleStatus;

public class VehicleRequestDTO {
    public String brand;
    public String model;
    public double rentPerHour;
    public VehicleStatus status;
    public String registrationNumber;
    public String imageUrl;
}
