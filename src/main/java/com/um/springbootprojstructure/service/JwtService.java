package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.entity.User;

public interface JwtService {
    String issueAccessToken(User user);

    String getSubject(String jwt);

    boolean isValid(String jwt);
}
