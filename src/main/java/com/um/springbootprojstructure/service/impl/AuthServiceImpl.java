package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.TokenResponse;
import com.um.springbootprojstructure.entity.RefreshToken;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.RefreshTokenRepository;
import com.um.springbootprojstructure.service.AuthService;
import com.um.springbootprojstructure.service.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.util.Base64;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final long refreshTtlSeconds;
    private final SecureRandom secureRandom = new SecureRandom();

    public AuthServiceImpl(
            RefreshTokenRepository refreshTokenRepository,
            JwtService jwtService,
            @Value("${app.jwt.refresh-ttl-seconds}") long refreshTtlSeconds
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
        this.refreshTtlSeconds = refreshTtlSeconds;
    }

    @Override
    public TokenResponse refresh(String refreshTokenValue) {
        RefreshToken rt = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (rt.isRevoked()) {
            throw new IllegalArgumentException("Refresh token revoked");
        }
        if (rt.getExpiresAt().isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Refresh token expired");
        }

        rt.setRevoked(true);
        refreshTokenRepository.save(rt);

        User user = rt.getUser();
        String newAccess = jwtService.issueAccessToken(user);

        RefreshToken newRt = new RefreshToken();
        newRt.setUser(user);
        newRt.setToken(nextRefreshTokenValue());
        newRt.setExpiresAt(OffsetDateTime.now().plusSeconds(refreshTtlSeconds));
        newRt.setRevoked(false);
        refreshTokenRepository.save(newRt);

        return new TokenResponse(newAccess, newRt.getToken());
    }

    @Override
    public void logout(String refreshTokenValue) {
        RefreshToken rt = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        // idempotent-ish: if already revoked, leave it revoked
        if (!rt.isRevoked()) {
            rt.setRevoked(true);
            refreshTokenRepository.save(rt);
        }
    }

    private String nextRefreshTokenValue() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
