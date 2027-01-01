package com.campus.seatreservation.user;

import com.campus.seatreservation.user.dto.RegisterRequest;
import com.campus.seatreservation.user.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Transactional
    public UserResponse register(RegisterRequest request){
        String studentNo = request.studentNo().trim();
        String name = request.name().trim();
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByStudentNo(studentNo)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "学号已存在");
        }
        if (userRepository.existsByEmail(email)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "邮箱已存在");
        }
        String password = passwordEncoder.encode(request.password());
        User user = User.createUser(studentNo, name, email, password);

        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }
}
