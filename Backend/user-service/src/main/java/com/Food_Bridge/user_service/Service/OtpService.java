package com.Food_Bridge.user_service.Service;

import org.springframework.stereotype.Service;

@Service
public interface OtpService {
    void sendOtpForEmail(String email);
    void sendOtpForNumber(String number);
}
