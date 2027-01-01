package com.campus.seatreservation.user.auth;

import com.campus.seatreservation.user.UserService;
import com.campus.seatreservation.user.dto.UserResponse;
import com.campus.seatreservation.user.dto.RegisterRequest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest registerRequest){
        return userService.register(registerRequest);
    }
}
