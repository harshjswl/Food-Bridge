package com.Food_Bridge.user_service.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "otps")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 10)
    private String otpCode;


    @Column(nullable = false)
    private LocalDateTime expiryTime;


    @Column(nullable = true)
    private String email;

    @Column(nullable = true)
    private String number;


    @Column(nullable = false)
    private Boolean verified = false;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
