package com.example.bai3.service;

import com.example.bai3.entity.RefreshToken;
import com.example.bai3.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepository repository;

    public RefreshTokenService(RefreshTokenRepository repository) {
        this.repository = repository;
    }

    // Tạo Refresh Token mới
    public RefreshToken createRefreshToken(String userId, String deviceId) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setId(UUID.randomUUID().toString());
        refreshToken.setUserId(userId);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(Date.from(Instant.now().plus(30, ChronoUnit.DAYS))); // 30 ngày
        refreshToken.setDeviceId(deviceId != null ? deviceId : UUID.randomUUID().toString());
        return repository.save(refreshToken);
    }

    // Thu hồi token theo thiết bị
    public void revokeToken(String userId, String deviceId) {
        repository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    // Thu hồi toàn bộ token của user
    public void revokeAllTokens(String userId) {
        repository.deleteByUserId(userId);
    }

    // Dọn dẹp token hết hạn
    public void cleanupExpiredTokens() {
        repository.deleteByExpiryDateBefore(new Date());
    }
}
