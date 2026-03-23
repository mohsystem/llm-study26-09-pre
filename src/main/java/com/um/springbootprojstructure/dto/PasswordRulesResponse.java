package com.um.springbootprojstructure.dto;

import java.time.OffsetDateTime;

public class PasswordRulesResponse {

    private Integer minLength;
    private Integer maxLength;
    private Boolean requireUppercase;
    private Boolean requireLowercase;
    private Boolean requireDigit;
    private Boolean requireSpecial;
    private OffsetDateTime updatedAt;

    public Integer getMinLength() { return minLength; }
    public void setMinLength(Integer minLength) { this.minLength = minLength; }

    public Integer getMaxLength() { return maxLength; }
    public void setMaxLength(Integer maxLength) { this.maxLength = maxLength; }

    public Boolean getRequireUppercase() { return requireUppercase; }
    public void setRequireUppercase(Boolean requireUppercase) { this.requireUppercase = requireUppercase; }

    public Boolean getRequireLowercase() { return requireLowercase; }
    public void setRequireLowercase(Boolean requireLowercase) { this.requireLowercase = requireLowercase; }

    public Boolean getRequireDigit() { return requireDigit; }
    public void setRequireDigit(Boolean requireDigit) { this.requireDigit = requireDigit; }

    public Boolean getRequireSpecial() { return requireSpecial; }
    public void setRequireSpecial(Boolean requireSpecial) { this.requireSpecial = requireSpecial; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
