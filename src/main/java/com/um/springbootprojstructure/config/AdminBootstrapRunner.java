package com.um.springbootprojstructure.config;

import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.PublicRefGenerator;
import com.um.springbootprojstructure.service.PromptLogService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminBootstrapRunner implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PromptLogService promptLogService;
    private final PublicRefGenerator publicRefGenerator;

    @Value("${app.bootstrap-admin.enabled:true}")
    private boolean enabled;

    @Value("${app.bootstrap-admin.email:admin@example.com}")
    private String email;

    @Value("${app.bootstrap-admin.first-name:Admin}")
    private String firstName;

    @Value("${app.bootstrap-admin.last-name:User}")
    private String lastName;

    public AdminBootstrapRunner(UserRepository userRepository, PromptLogService promptLogService, PublicRefGenerator publicRefGenerator) {
        this.userRepository = userRepository;
        this.promptLogService = promptLogService;
        this.publicRefGenerator = publicRefGenerator;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!enabled) return;

        if (userRepository.existsByEmail(email)) {
            return;
        }

        User admin = new User();
        admin.setFirstName(firstName);
        admin.setLastName(lastName);
        admin.setEmail(email);
        admin.setRole(Role.ADMIN);
        admin.setActive(true);
        admin.setPublicRef(publicRefGenerator.generate());

        userRepository.save(admin);
        promptLogService.logUserPrompt("BOOTSTRAP created ADMIN account: " + email);
    }
}
