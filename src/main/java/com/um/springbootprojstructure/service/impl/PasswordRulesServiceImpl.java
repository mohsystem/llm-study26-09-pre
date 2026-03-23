package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.entity.PasswordRules;
import com.um.springbootprojstructure.repository.PasswordRulesRepository;
import com.um.springbootprojstructure.service.PasswordRulesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PasswordRulesServiceImpl implements PasswordRulesService {

    private final PasswordRulesRepository repo;

    public PasswordRulesServiceImpl(PasswordRulesRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public PasswordRulesResponse getActiveRules() {
        PasswordRules rules = repo.findFirstByActiveTrueOrderByUpdatedAtDesc()
                .orElseGet(() -> repo.save(defaultRules()));
        return toResponse(rules);
    }

    @Override
    public PasswordRulesResponse updateActiveRules(PasswordRulesRequest request) {
        if (request.getMinLength() > request.getMaxLength()) {
            throw new IllegalArgumentException("minLength must be <= maxLength");
        }

        PasswordRules rules = repo.findFirstByActiveTrueOrderByUpdatedAtDesc()
                .orElseGet(this::defaultRules);

        rules.setActive(true);
        rules.setMinLength(request.getMinLength());
        rules.setMaxLength(request.getMaxLength());
        rules.setRequireUppercase(request.getRequireUppercase());
        rules.setRequireLowercase(request.getRequireLowercase());
        rules.setRequireDigit(request.getRequireDigit());
        rules.setRequireSpecial(request.getRequireSpecial());

        PasswordRules saved = repo.save(rules);
        return toResponse(saved);
    }

    private PasswordRules defaultRules() {
        PasswordRules r = new PasswordRules();
        r.setActive(true);
        r.setMinLength(12);
        r.setMaxLength(128);
        r.setRequireUppercase(true);
        r.setRequireLowercase(true);
        r.setRequireDigit(true);
        r.setRequireSpecial(true);
        return r;
    }

    private PasswordRulesResponse toResponse(PasswordRules r) {
        PasswordRulesResponse res = new PasswordRulesResponse();
        res.setMinLength(r.getMinLength());
        res.setMaxLength(r.getMaxLength());
        res.setRequireUppercase(r.isRequireUppercase());
        res.setRequireLowercase(r.isRequireLowercase());
        res.setRequireDigit(r.isRequireDigit());
        res.setRequireSpecial(r.isRequireSpecial());
        res.setUpdatedAt(r.getUpdatedAt());
        return res;
    }
}
