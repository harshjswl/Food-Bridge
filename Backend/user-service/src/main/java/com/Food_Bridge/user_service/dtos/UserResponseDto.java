package com.Food_Bridge.user_service.dtos;

import com.Food_Bridge.user_service.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private long id;
    private String firstName;
    private String lastName;
    private String number;
    private String email;
    private Boolean emailVerified;
    private Boolean numberVerified;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;


    public static UserResponseDto fromUser(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .number(user.getNumber())
                .email(user.getEmail())
                .emailVerified(user.getEmailVerified())
                .numberVerified(user.getNumberVerified())
                .lastLoginAt(user.getLastLoginAt())
                .createdAt(user.getCreatedAt())
                .build();
    }
}