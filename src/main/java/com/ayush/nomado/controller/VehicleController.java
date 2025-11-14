package com.ayush.nomado.controller;

import com.ayush.nomado.dto.VehicleRequestDTO;
import com.ayush.nomado.dto.VehicleResponseDTO;
import com.ayush.nomado.service.IVehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final IVehicleService vehicleService;

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponseDTO> getVehicleById(@PathVariable Long id) {
        Optional<VehicleResponseDTO> vehicle = vehicleService.getVehicleById(id);
        return vehicle.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<VehicleResponseDTO> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/available")
    public List<VehicleResponseDTO> getAvailableVehicles() {
        return vehicleService.getAvailableVehicles();
    }
}