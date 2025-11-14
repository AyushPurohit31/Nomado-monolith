package com.ayush.nomado.service;

import com.ayush.nomado.dto.VehicleRequestDTO;
import com.ayush.nomado.dto.VehicleResponseDTO;
import com.ayush.nomado.enums.VehicleStatus;
import java.util.List;
import java.util.Optional;

public interface IVehicleService {
    VehicleResponseDTO createVehicle(VehicleRequestDTO dto);
    Optional<VehicleResponseDTO> getVehicleById(Long id);
    List<VehicleResponseDTO> getAllVehicles();
    VehicleResponseDTO updateVehicle(Long id, VehicleRequestDTO dto);
    boolean deleteVehicle(Long id);
    List<VehicleResponseDTO> getAvailableVehicles();
    void updateVehicleStatus(Long vehicleId, VehicleStatus status);
}
