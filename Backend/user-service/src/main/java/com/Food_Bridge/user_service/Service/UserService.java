package com.Food_Bridge.user_service.Service;

import com.Food_Bridge.user_service.dtos.RegisterRequestDto;
import com.Food_Bridge.user_service.dtos.TokenResponseDto;

public interface UserService {
    TokenResponseDto registerUser(RegisterRequestDto requestDto);


}
