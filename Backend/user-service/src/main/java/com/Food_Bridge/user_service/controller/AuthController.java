package com.Food_Bridge.user_service.controller;

import com.Food_Bridge.user_service.Service.RefreshTokenService;
import com.Food_Bridge.user_service.Service.UserService;
import com.Food_Bridge.user_service.dtos.*;
import com.Food_Bridge.user_service.exception.TokenRefreshException;
import com.Food_Bridge.user_service.model.RefreshToken;
import com.Food_Bridge.user_service.model.User;
import com.Food_Bridge.user_service.repository.UserRepository;
import com.Food_Bridge.user_service.config.JwtTokenProvider;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/register")
    public ResponseEntity<TokenResponseDto> register(@Valid @RequestBody RegisterRequestDto requestDto) {
        TokenResponseDto tokenResponseDto = userService.registerUser(requestDto);
        return new ResponseEntity<>(tokenResponseDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDto> authenticateUser(@Valid @RequestBody LoginRequestDto loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmailOrNumber(), loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // authentication.getName() returns the username set in CustomUserDetailsService (we use email)
        String principalEmail = authentication.getName();

        // find the User entity by email (principalEmail)
        User user = userRepository.findByEmail(principalEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + principalEmail));

        // create tokens
        String accessToken = jwtTokenProvider.generateAccessToken(user.getEmail());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return ResponseEntity.ok(TokenResponseDto.builder()
                .message("Login successful.")
                .token(accessToken)
                .refreshToken(refreshToken.getToken())
                .user(UserResponseDto.fromUser(user))
                .build());
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponseDto> refreshToken(@Valid @RequestBody RefreshTokenRequestDto request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String accessToken = jwtTokenProvider.generateAccessToken(user.getEmail());
                    return ResponseEntity.ok(RefreshTokenResponseDto.builder()
                            .accessToken(accessToken)
                            .refreshToken(requestRefreshToken)
                            .build());
                })
                .orElseThrow(() -> new TokenRefreshException("Invalid refresh token"));
    }
}
