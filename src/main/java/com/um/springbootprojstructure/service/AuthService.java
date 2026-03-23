package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.TokenResponse;

public interface AuthService {
    TokenResponse refresh(String refreshToken);
    void logout(String refreshToken);
}
