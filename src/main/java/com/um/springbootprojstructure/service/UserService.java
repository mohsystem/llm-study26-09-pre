package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserProfileResponse;
import com.um.springbootprojstructure.dto.UserProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {
    UserResponse create(UserCreateRequest request);

    UserResponse getById(Long id);

    UserResponse getByPublicRef(String publicRef);

    UserProfileResponse getProfileByPublicRef(String publicRef);

    UserProfileResponse updateProfileByPublicRef(String publicRef, UserProfileUpdateRequest request);

    List<UserResponse> getAll();

    UserResponse update(Long id, UserUpdateRequest request);

    void delete(Long id);
}
