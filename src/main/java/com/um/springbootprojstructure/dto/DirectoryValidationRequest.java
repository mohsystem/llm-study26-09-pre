package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.Size;

public class DirectoryValidationRequest {

    // At least one of these should be provided (we validate in service)
    @Size(max = 150)
    private String email;

    @Size(max = 100)
    private String uid;

    @Size(max = 100)
    private String username; // e.g., sAMAccountName

    // optional: help disambiguate / cross-check
    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}
