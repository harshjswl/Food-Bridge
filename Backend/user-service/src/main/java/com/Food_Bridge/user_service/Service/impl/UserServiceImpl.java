package com.Food_Bridge.user_service.Service.impl;

import com.Food_Bridge.user_service.Service.RefreshTokenService;
import com.Food_Bridge.user_service.Service.UserService;
import com.Food_Bridge.user_service.config.JwtTokenProvider;
import com.Food_Bridge.user_service.dtos.RegisterRequestDto;
import com.Food_Bridge.user_service.dtos.TokenResponseDto;
import com.Food_Bridge.user_service.dtos.UserResponseDto;
import com.Food_Bridge.user_service.exception.UserAlreadyExistsException;
import com.Food_Bridge.user_service.model.RefreshToken;
import com.Food_Bridge.user_service.model.User;
import com.Food_Bridge.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Override
    @Transactional
    public TokenResponseDto registerUser(RegisterRequestDto requestDto) {
        if (userRepository.findByEmail(requestDto.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("User with email " + requestDto.getEmail() + " already exists.");
        }
        if (userRepository.findByNumber(requestDto.getNumber()).isPresent()) {
            throw new UserAlreadyExistsException("User with number " + requestDto.getNumber() + " already exists.");
        }

        User user = User.builder()
                .firstName(requestDto.getFirstName())
                .lastName(requestDto.getLastName())
                .email(requestDto.getEmail())
                .number(requestDto.getNumber())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .emailVerified(false)
                .numberVerified(false)
                .build();

        User savedUser = userRepository.save(user);

        String accessToken = jwtTokenProvider.generateAccessToken(savedUser.getEmail());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(savedUser);

        return TokenResponseDto.builder()
                .message("Register successful.")
                .token(accessToken)
                .refreshToken(refreshToken.getToken())
                .user(UserResponseDto.fromUser(savedUser))
                .build();
    }
}
