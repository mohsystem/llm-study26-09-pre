package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.service.PasswordRulesService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/accounts/password-rules")
public class AdminPasswordRulesController {

    private final PasswordRulesService passwordRulesService;

    public AdminPasswordRulesController(PasswordRulesService passwordRulesService) {
        this.passwordRulesService = passwordRulesService;
    }

    @GetMapping
    public PasswordRulesResponse getRules() {
        return passwordRulesService.getActiveRules();
    }

    @PutMapping
    public PasswordRulesResponse updateRules(@Valid @RequestBody PasswordRulesRequest request) {
        return passwordRulesService.updateActiveRules(request);
    }
}
