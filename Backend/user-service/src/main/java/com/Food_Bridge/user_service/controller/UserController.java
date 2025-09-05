package com.Food_Bridge.user_service.controller;

import com.Food_Bridge.user_service.dtos.UserResponseDto;
import com.Food_Bridge.user_service.model.User;
import com.Food_Bridge.user_service.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getCurrentUser(Authentication authentication) {
        String email = authentication.getName(); // internally always stored as email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return ResponseEntity.ok(UserResponseDto.fromUser(user));
    }
}
