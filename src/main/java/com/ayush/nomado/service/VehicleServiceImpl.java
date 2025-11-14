package com.ayush.nomado.service;

import com.ayush.nomado.dto.*;
import com.ayush.nomado.entity.Location;
import com.ayush.nomado.entity.Vehicle;
import com.ayush.nomado.entity.Booking;
import com.ayush.nomado.enums.VehicleStatus;
import com.ayush.nomado.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements IVehicleService {
    private final VehicleRepository vehicleRepository;

    @Override
    public void updateVehicleStatus(Long vehicleId, VehicleStatus status) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId).orElse(null);
        if (vehicle == null) throw new IllegalArgumentException("Vehicle not found");
        if (vehicle.getStatus() == VehicleStatus.BOOKED && status != VehicleStatus.AVAILABLE) {
            throw new IllegalStateException("Cannot update status of a booked vehicle unless returning to AVAILABLE");
        }
        vehicle.setStatus(status);
        vehicleRepository.save(vehicle);
    }

    @Override
    public VehicleResponseDTO createVehicle(VehicleRequestDTO dto) {
        Vehicle vehicle = toVehicle(dto);
        vehicle.setStatus(VehicleStatus.AVAILABLE); // Always set to AVAILABLE on creation
        Vehicle saved = vehicleRepository.save(vehicle);
        return toVehicleResponseDTO(saved);
    }

    public Optional<VehicleResponseDTO> getVehicleById(Long id) {
        return vehicleRepository.findById(id).map(this::toVehicleResponseDTO);
    }

    public List<VehicleResponseDTO> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(this::toVehicleResponseDTO).collect(Collectors.toList());
    }

    public VehicleResponseDTO updateVehicle(Long id, VehicleRequestDTO dto) {
        Optional<Vehicle> vehicleOpt = vehicleRepository.findById(id);
        if (vehicleOpt.isPresent()) {
            Vehicle vehicle = vehicleOpt.get();
            vehicle.setBrand(dto.brand);
            vehicle.setModel(dto.model);
            vehicle.setRentPerHour(dto.rentPerHour);
            vehicle.setStatus(dto.status);
            Vehicle updated = vehicleRepository.save(vehicle);
            return toVehicleResponseDTO(updated);
        }
        return null;
    }

    public boolean deleteVehicle(Long id) {
        if (vehicleRepository.existsById(id)) {
            vehicleRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<VehicleResponseDTO> getAvailableVehicles() {
        return vehicleRepository.findByStatus(VehicleStatus.AVAILABLE)
            .stream()
            .map(this::toVehicleResponseDTO)
            .collect(Collectors.toList());
    }

    private Vehicle toVehicle(VehicleRequestDTO dto) {
        return Vehicle.builder()
                .brand(dto.brand)
                .model(dto.model)
                .rentPerHour(dto.rentPerHour)
                .status(dto.status)
                .build();
    }

    private VehicleResponseDTO toVehicleResponseDTO(Vehicle vehicle) {
        VehicleResponseDTO dto = new VehicleResponseDTO();
        dto.vehicleId = vehicle.getVehicleId();
        dto.brand = vehicle.getBrand();
        dto.model = vehicle.getModel();
        dto.rentPerHour = vehicle.getRentPerHour();
        dto.status = vehicle.getStatus();
        if (vehicle.getBookings() != null) {
            dto.bookings = null;
        }
        return dto;
    }

    private BookingResponseDTO toBookingResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.bookingId = booking.getBookingId();
        dto.startTime = booking.getStartTime();
        dto.endTime = booking.getEndTime();
        dto.totalPrice = booking.getTotalPrice();
        dto.status = booking.getStatus();
        dto.vehicle = null;
        dto.user = null;
        dto.payment = null;
        return dto;
    }
}
