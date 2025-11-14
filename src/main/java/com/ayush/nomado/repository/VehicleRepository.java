package com.ayush.nomado.repository;

import com.ayush.nomado.entity.Vehicle;
import com.ayush.nomado.enums.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByStatus(VehicleStatus status);
}
