package com.Food_Bridge.user_service.repository;

import com.Food_Bridge.user_service.model.Otp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {

    Optional<Otp> findFirstByEmailAndVerifiedIsFalseOrderByCreatedAtDesc(String email);

    Optional<Otp> findFirstByNumberAndVerifiedIsFalseOrderByCreatedAtDesc(String number);
}
