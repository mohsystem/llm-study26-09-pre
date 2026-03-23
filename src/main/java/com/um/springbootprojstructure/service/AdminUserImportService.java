package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUserImportResult;
import org.springframework.web.multipart.MultipartFile;

public interface AdminUserImportService {
    AdminUserImportResult importUsersFromXml(MultipartFile file);
}
