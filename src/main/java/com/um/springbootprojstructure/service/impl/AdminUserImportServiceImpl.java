package com.um.springbootprojstructure.service.impl;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.um.springbootprojstructure.dto.AdminUserImportResult;
import com.um.springbootprojstructure.dto.legacy.LegacyUserXml;
import com.um.springbootprojstructure.dto.legacy.LegacyUsersXml;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.AdminUserImportService;
import com.um.springbootprojstructure.service.PublicRefGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.Locale;
import java.util.regex.Pattern;

@Service
@Transactional
public class AdminUserImportServiceImpl implements AdminUserImportService {

    private static final Pattern BASIC_EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final XmlMapper xmlMapper;
    private final UserRepository userRepository;
    private final PublicRefGenerator publicRefGenerator;

    public AdminUserImportServiceImpl(UserRepository userRepository, PublicRefGenerator publicRefGenerator) {
        this.xmlMapper = new XmlMapper();
        this.userRepository = userRepository;
        this.publicRefGenerator = publicRefGenerator;
    }

    @Override
    public AdminUserImportResult importUsersFromXml(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("XML file is required");
        }
        String contentType = file.getContentType();
        // contentType can be null depending on client; don't hard-fail on it
        if (contentType != null && !(contentType.contains("xml") || contentType.contains("text"))) {
            throw new IllegalArgumentException("Unsupported content type: " + contentType);
        }

        LegacyUsersXml legacy;
        try (InputStream is = file.getInputStream()) {
            legacy = xmlMapper.readValue(is, LegacyUsersXml.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Could not parse XML: " + e.getMessage());
        }

        AdminUserImportResult result = new AdminUserImportResult();
        int total = legacy.getUsers() == null ? 0 : legacy.getUsers().size();
        result.setTotalRecords(total);

        if (legacy.getUsers() == null) return result;

        int index = 0;
        for (LegacyUserXml record : legacy.getUsers()) {
            index++; // 1-based

            String email = safeTrim(record.getEmail());
            String firstName = safeTrim(record.getFirstName());
            String lastName = safeTrim(record.getLastName());

            // Validate required fields
            if (isBlank(email) || isBlank(firstName) || isBlank(lastName)) {
                result.addRejected(index, email, "Missing required field(s): firstName, lastName, email");
                continue;
            }
            if (!BASIC_EMAIL.matcher(email).matches()) {
                result.addRejected(index, email, "Invalid email format");
                continue;
            }

            // Skip if already exists by email
            if (userRepository.existsByEmail(email)) {
                result.addSkipped(index, email, "User with email already exists");
                continue;
            }

            try {
                User u = new User();
                u.setPublicRef(nextUniquePublicRef());
                u.setEmail(email);
                u.setFirstName(firstName);
                u.setLastName(lastName);
                
                // Set role with default USER
                Role role = Role.USER;
                if (record.getRole() != null) {
                    try {
                        role = Role.valueOf(record.getRole().toUpperCase(Locale.ROOT));
                    } catch (IllegalArgumentException e) {
                        // ignore bad role, stick with default
                    }
                }
                u.setRole(role);

                // Set active with default true
                boolean active = record.getActive() == null ? true : record.getActive();
                u.setActive(active);

                userRepository.save(u);
                result.addImported();
            } catch (Exception e) {
                result.addRejected(index, email, "Processing error: " + e.getMessage());
            }
        }

        return result;
    }

    private String nextUniquePublicRef() {
        String ref;
        do {
            ref = publicRefGenerator.generate();
        } while (userRepository.existsByPublicRef(ref));
        return ref;
    }

    private String safeTrim(String s) {
        return s == null ? null : s.trim();
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
