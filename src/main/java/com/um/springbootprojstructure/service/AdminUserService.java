package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUserMergeRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeResult;
import com.um.springbootprojstructure.dto.UserRoleResponse;
import com.um.springbootprojstructure.entity.Role;

public interface AdminUserService {
    AdminUserMergeResult mergeUsers(AdminUserMergeRequest request);
    UserRoleResponse updateUserRole(Long id, Role role);
}
