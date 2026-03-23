package com.um.springbootprojstructure.mapper;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserProfileResponse;
import com.um.springbootprojstructure.dto.UserProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.dto.UserUpdateRequest;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserCreateRequest req) {
        User u = new User();
        u.setFirstName(req.getFirstName());
        u.setLastName(req.getLastName());
        u.setEmail(req.getEmail());
        u.setRole(Role.USER);
        u.setActive(true);
        return u;
    }

    public void updateEntity(User u, UserUpdateRequest req) {
        u.setFirstName(req.getFirstName());
        u.setLastName(req.getLastName());
        u.setEmail(req.getEmail());
        u.setActive(req.isActive());
        u.setRole(req.getRole());
    }

    public UserResponse toResponse(User u) {
        UserResponse r = new UserResponse();
        r.setId(u.getId());
        r.setPublicRef(u.getPublicRef());
        r.setFirstName(u.getFirstName());
        r.setLastName(u.getLastName());
        r.setEmail(u.getEmail());
        r.setRole(u.getRole());
        r.setActive(u.isActive());
        r.setCreatedAt(u.getCreatedAt());
        r.setUpdatedAt(u.getUpdatedAt());
        return r;
    }

    public void updateProfileFields(User u, UserProfileUpdateRequest req) {
        u.setFirstName(req.getFirstName());
        u.setLastName(req.getLastName());
    }

    public UserProfileResponse toProfileResponse(User u) {
        UserProfileResponse r = new UserProfileResponse();
        r.setPublicRef(u.getPublicRef());
        r.setFirstName(u.getFirstName());
        r.setLastName(u.getLastName());
        r.setCreatedAt(u.getCreatedAt());
        r.setUpdatedAt(u.getUpdatedAt());
        return r;
    }
}
