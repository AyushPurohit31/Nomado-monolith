package com.ayush.nomado.service;

import com.ayush.nomado.dto.RegisterRequestDTO;
import com.ayush.nomado.dto.UserRequestDTO;
import com.ayush.nomado.dto.UserResponseDTO;
import com.ayush.nomado.dto.BookingResponseDTO;
import java.util.List;
import java.util.Optional;

public interface IUserService {
    UserResponseDTO createUser(RegisterRequestDTO dto);
    Optional<UserResponseDTO> getUserById(Long id);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO updateUser(Long id, UserRequestDTO dto);
    boolean deleteUser(Long id);
    Optional<UserResponseDTO> findByEmail(String email);
    List<BookingResponseDTO> getUserBookings(Long userId);
}
