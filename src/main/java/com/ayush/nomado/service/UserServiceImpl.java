package com.ayush.nomado.service;

import com.ayush.nomado.dto.*;
import com.ayush.nomado.entity.User;
import com.ayush.nomado.entity.Booking;
import com.ayush.nomado.enums.Role;
import com.ayush.nomado.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO createUser(RegisterRequestDTO dto) {
        User user = toUserFromRegister(dto);
        User saved = userRepository.save(user);
        return toUserResponseDTO(saved);
    }

    public Optional<UserResponseDTO> getUserById(Long id) {
        return userRepository.findById(id).map(this::toUserResponseDTO);
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toUserResponseDTO).collect(toList());
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setName(dto.name);
            user.setEmail(dto.email);
            user.setPassword(dto.password);
            user.setRole(dto.role);
            User updated = userRepository.save(user);
            return toUserResponseDTO(updated);
        }
        return null;
    }

    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<UserResponseDTO> findByEmail(String email) {
        User user = userRepository.findByEmail(email);
        return Optional.ofNullable(user != null ? toUserResponseDTO(user) : null);
    }

    public List<BookingResponseDTO> getUserBookings(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent() && userOpt.get().getBookings() != null) {
            return userOpt.get().getBookings().stream()
                    .map(this::toBookingResponseDTO)
                    .collect(toList());
        }
        return emptyList();
    }

    private User toUser(UserRequestDTO dto) {
        return User.builder()
                .name(dto.name)
                .email(dto.email)
                .password(dto.password)
                .role(dto.role)
                .build();
    }

    private User toUserFromRegister(RegisterRequestDTO dto) {
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.CUSTOMER)
                .build();
    }

    private UserResponseDTO toUserResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.userId = user.getUserId();
        dto.name = user.getName();
        dto.email = user.getEmail();
        dto.role = user.getRole();
        if (user.getBookings() != null) {
            dto.bookings = user.getBookings().stream().map(this::toBookingResponseDTO).collect(toList());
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
        if (booking.getVehicle() != null) {
            VehicleResponseDTO vehicleDto = new VehicleResponseDTO();
            vehicleDto.brand = booking.getVehicle().getBrand();
            vehicleDto.model = booking.getVehicle().getModel();
            vehicleDto.status = booking.getVehicle().getStatus();
            vehicleDto.registrationNumber = booking.getVehicle().getRegistrationNumber();
            vehicleDto.imageUrl = booking.getVehicle().getImageUrl();
            vehicleDto.bookings = null;
            dto.vehicle = vehicleDto;
        }
        if (booking.getUser() != null) {
            dto.user = null;
        }
        dto.payment = null;
        return dto;
    }
}
