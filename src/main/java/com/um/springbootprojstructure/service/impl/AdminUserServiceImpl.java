package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.AdminUserMergeRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeResult;
import com.um.springbootprojstructure.dto.UserRoleResponse;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.AdminUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    private final UserRepository userRepository;

    public AdminUserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public AdminUserMergeResult mergeUsers(AdminUserMergeRequest request) {
        User source = userRepository.findByPublicRef(request.getSourcePublicRef())
                .orElseThrow(() -> new IllegalArgumentException("Source user not found"));
        User target = userRepository.findByPublicRef(request.getTargetPublicRef())
                .orElseThrow(() -> new IllegalArgumentException("Target user not found"));

        if (source.getId().equals(target.getId())) {
            throw new IllegalArgumentException("Source and target must be different users");
        }

        AdminUserMergeResult result = new AdminUserMergeResult();
        result.setSourcePublicRef(source.getPublicRef());
        result.setTargetPublicRef(target.getPublicRef());

        // Sane defaults as requested in prompt:
        // target keeps current non-blank values
        // if blank/null in target but present in source, copy
        if ((target.getFirstName() == null || target.getFirstName().isBlank()) && 
            (source.getFirstName() != null && !source.getFirstName().isBlank())) {
            target.setFirstName(source.getFirstName());
            result.addChange("firstName copied from source");
        }

        if ((target.getLastName() == null || target.getLastName().isBlank()) && 
            (source.getLastName() != null && !source.getLastName().isBlank())) {
            target.setLastName(source.getLastName());
            result.addChange("lastName copied from source");
        }

        // email is NOT changed

        // source marked active=false
        source.setActive(false);
        result.setSourceDeactivated(true);
        result.addChange("source account deactivated");

        userRepository.save(target);
        userRepository.save(source);

        return result;
    }

    @Override
    public UserRoleResponse updateUserRole(Long id, Role role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));

        user.setRole(role);
        User saved = userRepository.save(user);

        return new UserRoleResponse(saved.getId(), saved.getPublicRef(), saved.getRole());
    }
}
