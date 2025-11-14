package com.ayush.nomado.repository;

import com.ayush.nomado.entity.Booking;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("SELECT b FROM Booking b WHERE b.vehicle.vehicleId = :vehicleId AND b.status <> 'CANCELLED' AND ((b.startTime < :endTime AND b.endTime > :startTime))")
    List<Booking> findOverlappingBookings(@Param("vehicleId") Long vehicleId, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}
