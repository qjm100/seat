package com.campus.seatreservation.user.dto;

import com.campus.seatreservation.user.Role;
import com.campus.seatreservation.user.User;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String studentNo,
        String name,
        String email,
        Role role,
        boolean enabled,
        Instant createAt
) {
    public static UserResponse from(User user){
        return new UserResponse(
                user.getId(),
                user.getStudentNo(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.isEnabled(),
                user.getCreateAt()
        );
    }
}
