package com.um.springbootprojstructure.dto;

import java.util.HashMap;
import java.util.Map;

public class DirectoryMatchResponse {

    private boolean matched;
    private String dn;

    // common attributes (may be null depending on directory)
    private String uid;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String displayName;

    // raw attributes if you want to expose more data (optional)
    private Map<String, Object> attributes = new HashMap<>();

    public boolean isMatched() { return matched; }
    public void setMatched(boolean matched) { this.matched = matched; }

    public String getDn() { return dn; }
    public void setDn(String dn) { this.dn = dn; }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }
}
