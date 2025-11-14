package com.ayush.nomado.dto;

import com.ayush.nomado.enums.Role;
import java.util.List;

public class UserResponseDTO {
    public Long userId;
    public String name;
    public String email;
    public Role role;
    public String profileImageUrl;
    public List<BookingResponseDTO> bookings;
}
