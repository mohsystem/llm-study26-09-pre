package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.DirectoryMatchResponse;
import com.um.springbootprojstructure.dto.DirectoryValidationRequest;
import com.um.springbootprojstructure.service.DirectoryValidationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.filter.AndFilter;
import org.springframework.ldap.filter.EqualsFilter;
import org.springframework.ldap.filter.OrFilter;
import org.springframework.stereotype.Service;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import java.util.List;

@Service
public class LdapDirectoryValidationService implements DirectoryValidationService {

    private final LdapTemplate ldapTemplate;

    @Value("${app.ldap.enabled:false}")
    private boolean enabled;

    @Value("${app.ldap.user-search-base:}")
    private String userSearchBase;

    public LdapDirectoryValidationService(LdapTemplate ldapTemplate) {
        this.ldapTemplate = ldapTemplate;
    }

    @Override
    public DirectoryMatchResponse validate(DirectoryValidationRequest request) {
        if (!enabled) {
            throw new IllegalStateException("LDAP validation is disabled (app.ldap.enabled=false)");
        }

        if (isBlank(request.getEmail()) && isBlank(request.getUid()) && isBlank(request.getUsername())) {
            throw new IllegalArgumentException("Provide at least one identifier: email, uid, or username");
        }

        // Build filter: (|(mail=...)(uid=...)(sAMAccountName=...)) plus optional name checks
        OrFilter or = new OrFilter();
        if (!isBlank(request.getEmail())) {
            or.or(new EqualsFilter("mail", request.getEmail().trim()));
        }
        if (!isBlank(request.getUid())) {
            or.or(new EqualsFilter("uid", request.getUid().trim()));
        }
        if (!isBlank(request.getUsername())) {
            // for Active Directory; if your LDAP uses a different attribute, change it in config or here
            or.or(new EqualsFilter("sAMAccountName", request.getUsername().trim()));
        }

        AndFilter and = new AndFilter();
        and.and(or);

        if (!isBlank(request.getFirstName())) {
            and.and(new EqualsFilter("givenName", request.getFirstName().trim()));
        }
        if (!isBlank(request.getLastName())) {
            and.and(new EqualsFilter("sn", request.getLastName().trim()));
        }

        List<DirectoryMatchResponse> matches = ldapTemplate.search(
                userSearchBase,
                and.encode(),
                (AttributesMapper<DirectoryMatchResponse>) attrs -> map(attrs)
        );

        if (matches.isEmpty()) {
            DirectoryMatchResponse res = new DirectoryMatchResponse();
            res.setMatched(false);
            return res;
        }

        DirectoryMatchResponse res = matches.get(0);
        res.setMatched(true);
        return res;
    }

    private DirectoryMatchResponse map(Attributes attrs) throws NamingException {
        DirectoryMatchResponse res = new DirectoryMatchResponse();

        res.setUid(get(attrs, "uid"));
        res.setUsername(get(attrs, "sAMAccountName"));
        res.setEmail(get(attrs, "mail"));
        res.setFirstName(get(attrs, "givenName"));
        res.setLastName(get(attrs, "sn"));
        res.setDisplayName(get(attrs, "displayName"));

        // Map all attributes to the raw attributes map
        NamingEnumeration<? extends Attribute> allAttrs = attrs.getAll();
        while (allAttrs.hasMore()) {
            Attribute attr = allAttrs.next();
            res.getAttributes().put(attr.getID(), attr.get());
        }

        return res;
    }

    private String get(Attributes attrs, String id) throws NamingException {
        Attribute attr = attrs.get(id);
        if (attr == null) return null;
        Object val = attr.get();
        return val == null ? null : val.toString();
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
