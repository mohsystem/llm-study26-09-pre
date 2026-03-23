package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.*;
import com.um.springbootprojstructure.service.AdminUserImportService;
import com.um.springbootprojstructure.service.AdminUserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final AdminUserImportService adminUserImportService;
    private final DirectoryValidationService directoryValidationService;

    public AdminUserController(AdminUserService adminUserService,
                               AdminUserImportService adminUserImportService,
                               DirectoryValidationService directoryValidationService) {
        this.adminUserService = adminUserService;
        this.adminUserImportService = adminUserImportService;
        this.directoryValidationService = directoryValidationService;
    }

    @PostMapping("/merge")
    public AdminUserMergeResult merge(@Valid @RequestBody AdminUserMergeRequest request) {
        return adminUserService.mergeUsers(request);
    }

    @PutMapping("/{id}/role")
    public UserRoleResponse updateRole(@PathVariable Long id,
                                       @Valid @RequestBody UpdateUserRoleRequest request) {
        return adminUserService.updateUserRole(id, request.getRole());
    }

    @PostMapping("/import-xml")
    public AdminUserImportResult importUsers(@RequestParam("file") MultipartFile file) {
        return adminUserImportService.importUsersFromXml(file);
    }

    @PostMapping("/validate-directory")
    public DirectoryMatchResponse validateDirectory(@Valid @RequestBody DirectoryValidationRequest request) {
        return directoryValidationService.validate(request);
    }
}
