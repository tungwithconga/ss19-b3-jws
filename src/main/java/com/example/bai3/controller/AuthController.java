package com.example.bai3.controller;

import com.example.bai3.entity.RefreshToken;
import com.example.bai3.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final RefreshTokenService refreshTokenService;

    public AuthController(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    // Tạo Refresh Token (mô phỏng đăng nhập)
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestParam String userId, @RequestParam String deviceId) {
        RefreshToken token = refreshTokenService.createRefreshToken(userId, deviceId);
        return ResponseEntity.ok(token);
    }

    // Logout một thiết bị
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestParam String userId, @RequestParam String deviceId) {
        refreshTokenService.revokeToken(userId, deviceId);
        return ResponseEntity.ok("Logged out from device: " + deviceId);
    }

    // Logout toàn bộ thiết bị
    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAll(@RequestParam String userId) {
        refreshTokenService.revokeAllTokens(userId);
        return ResponseEntity.ok("Logged out from all devices");
    }

    // Dọn dẹp token hết hạn
    @PostMapping("/cleanup")
    public ResponseEntity<?> cleanup() {
        refreshTokenService.cleanupExpiredTokens();
        return ResponseEntity.ok("Expired tokens cleaned up");
    }
}
