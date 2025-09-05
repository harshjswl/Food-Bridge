package com.Food_Bridge.user_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TokenResponseDto {
        private String message;
        private String token; // access token
        private String refreshToken;
        private UserResponseDto user;
}
