package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserProfileResponse;
import com.um.springbootprojstructure.dto.UserProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.dto.UserUpdateRequest;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.mapper.UserMapper;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.PublicRefGenerator;
import com.um.springbootprojstructure.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PublicRefGenerator publicRefGenerator;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper, PublicRefGenerator publicRefGenerator) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.publicRefGenerator = publicRefGenerator;
    }

    private String nextUniquePublicRef() {
        for (int i = 0; i < 10; i++) {
            String ref = publicRefGenerator.generate();
            if (!userRepository.existsByPublicRef(ref)) return ref;
        }
        throw new IllegalStateException("Could not generate unique publicRef after multiple attempts");
    }

    @Override
    public UserResponse create(UserCreateRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + request.getEmail());
        }
        User u = userMapper.toEntity(request);
        u.setPublicRef(nextUniquePublicRef());

        User saved = userRepository.save(u);
        return userMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getByPublicRef(String publicRef) {
        User u = userRepository.findByPublicRef(publicRef)
                .orElseThrow(() -> new IllegalArgumentException("User not found for publicRef: " + publicRef));
        return userMapper.toResponse(u);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponse getProfileByPublicRef(String publicRef) {
        User u = userRepository.findByPublicRef(publicRef)
                .orElseThrow(() -> new IllegalArgumentException("User not found for publicRef: " + publicRef));
        return userMapper.toProfileResponse(u);
    }

    @Override
    public UserProfileResponse updateProfileByPublicRef(String publicRef, UserProfileUpdateRequest request) {
        User u = userRepository.findByPublicRef(publicRef)
                .orElseThrow(() -> new IllegalArgumentException("User not found for publicRef: " + publicRef));

        userMapper.updateProfileFields(u, request);
        User saved = userRepository.save(u);

        return userMapper.toProfileResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        userMapper.updateEntity(user, request);
        User saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found");
        }
        userRepository.deleteById(id);
    }
}
