package com.ayush.nomado.controller;

import com.ayush.nomado.dto.BookingResponseDTO;
import com.ayush.nomado.dto.UserRequestDTO;
import com.ayush.nomado.dto.UserResponseDTO;
import com.ayush.nomado.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        Optional<UserResponseDTO> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/bookings")
    public List<BookingResponseDTO> getUserBookings(@PathVariable Long id) {
        return userService.getUserBookings(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO userDto) {
        UserResponseDTO updated = userService.updateUser(id, userDto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
}
