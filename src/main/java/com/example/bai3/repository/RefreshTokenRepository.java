package com.example.bai3.repository;

import com.example.bai3.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    @Transactional
    void deleteByUserId(String userId);

    @Transactional
    void deleteByUserIdAndDeviceId(String userId, String deviceId);

    @Transactional
    void deleteByExpiryDateBefore(Date now);
}
