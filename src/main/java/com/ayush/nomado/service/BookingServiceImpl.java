package com.ayush.nomado.service;

import com.ayush.nomado.dto.BookingRequestDTO;
import com.ayush.nomado.dto.BookingResponseDTO;
import com.ayush.nomado.dto.UserResponseDTO;
import com.ayush.nomado.dto.VehicleResponseDTO;
import com.ayush.nomado.dto.PaymentResponseDTO;
import com.ayush.nomado.entity.Booking;
import com.ayush.nomado.entity.User;
import com.ayush.nomado.entity.Vehicle;
import com.ayush.nomado.enums.BookingStatus;
import com.ayush.nomado.enums.VehicleStatus;
import com.ayush.nomado.repository.BookingRepository;
import com.ayush.nomado.repository.UserRepository;
import com.ayush.nomado.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements IBookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {
        Vehicle vehicle = vehicleRepository.findById(dto.vehicleId).orElse(null);
        if (vehicle == null || vehicle.getStatus() !=  VehicleStatus.AVAILABLE) {
            throw new IllegalStateException("Vehicle not available for booking.");
        }
        Booking booking = toBooking(dto);
        booking.setStatus(com.ayush.nomado.enums.BookingStatus.CONFIRMED);
        Booking saved = bookingRepository.save(booking);
        vehicle.setStatus(com.ayush.nomado.enums.VehicleStatus.BOOKED);
        vehicleRepository.save(vehicle);
        return toBookingResponseDTO(saved);
    }

    @Override
    public Optional<BookingResponseDTO> getBookingById(Long id) {
        return bookingRepository.findById(id).map(this::toBookingResponseDTO);
    }

    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll().stream().map(this::toBookingResponseDTO).collect(Collectors.toList());
    }

    @Override
    public BookingResponseDTO updateBookingStatus(Long id, BookingStatus status) {
        Optional<Booking> bookingOpt = bookingRepository.findById(id);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            booking.setStatus(status);
            Booking updated = bookingRepository.save(booking);
            return toBookingResponseDTO(updated);
        }
        return null;
    }

    @Override
    public BookingResponseDTO cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking == null) throw new IllegalArgumentException("Booking not found.");
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException("Only CONFIRMED bookings can be cancelled.");
        }
        booking.setStatus(com.ayush.nomado.enums.BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        Vehicle vehicle = booking.getVehicle();
        if (vehicle != null) {
            vehicle.setStatus(VehicleStatus.AVAILABLE);
            vehicleRepository.save(vehicle);
        }
        return toBookingResponseDTO(booking);
    }

    @Override
    public BookingResponseDTO completeBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking == null) throw new IllegalArgumentException("Booking not found.");
        if (booking.getEndTime().isBefore(LocalDateTime.now())) {
            booking.setStatus(BookingStatus.COMPLETED);
            bookingRepository.save(booking);
        }
        return toBookingResponseDTO(booking);
    }

    private Booking toBooking(BookingRequestDTO dto) {
        User user = userRepository.findById(dto.userId).orElse(null);
        Vehicle vehicle = vehicleRepository.findById(dto.vehicleId).orElse(null);
        return Booking.builder()
                .user(user)
                .vehicle(vehicle)
                .startTime(dto.startTime)
                .endTime(dto.endTime)
                .totalPrice(dto.totalPrice)
                .build();
    }

    private BookingResponseDTO toBookingResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.bookingId = booking.getBookingId();
        dto.startTime = booking.getStartTime();
        dto.endTime = booking.getEndTime();
        dto.totalPrice = booking.getTotalPrice();
        dto.status = booking.getStatus();
        if (booking.getUser() != null) {
            UserResponseDTO userDto = new UserResponseDTO();
            userDto.userId = booking.getUser().getUserId();
            userDto.name = booking.getUser().getName();
            userDto.email = booking.getUser().getEmail();
            userDto.role = booking.getUser().getRole();
            userDto.bookings = null;
            dto.user = userDto;
        }
        if (booking.getVehicle() != null) {
            VehicleResponseDTO vehicleDto = new VehicleResponseDTO();
            vehicleDto.vehicleId = booking.getVehicle().getVehicleId();
            vehicleDto.brand = booking.getVehicle().getBrand();
            vehicleDto.model = booking.getVehicle().getModel();
            vehicleDto.rentPerHour = booking.getVehicle().getRentPerHour();
            vehicleDto.status = booking.getVehicle().getStatus();
            vehicleDto.registrationNumber = booking.getVehicle().getRegistrationNumber();
            vehicleDto.imageUrl = booking.getVehicle().getImageUrl();
            vehicleDto.bookings = null;
            dto.vehicle = vehicleDto;
        }
        if (booking.getPayment() != null) {
            PaymentResponseDTO paymentDto = new PaymentResponseDTO();
            paymentDto.paymentId = booking.getPayment().getPaymentId();
            paymentDto.amount = booking.getPayment().getAmount();
            paymentDto.status = booking.getPayment().getStatus();
            paymentDto.paymentDate = booking.getPayment().getPaymentDate();
            paymentDto.booking = null;
            dto.payment = paymentDto;
        }
        return dto;
    }
}
