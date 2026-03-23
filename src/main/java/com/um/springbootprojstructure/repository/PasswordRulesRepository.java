package com.um.springbootprojstructure.repository;

import com.um.springbootprojstructure.entity.PasswordRules;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordRulesRepository extends JpaRepository<PasswordRules, Long> {
    Optional<PasswordRules> findFirstByActiveTrueOrderByUpdatedAtDesc();
}
