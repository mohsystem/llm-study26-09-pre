package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.CustomUserDetailsService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsServiceImpl implements CustomUserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String publicRef) throws UsernameNotFoundException {
        User u = userRepository.findByPublicRef(publicRef)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + publicRef));

        // No password-based auth here; password is irrelevant for JWT-authenticated requests.
        return new org.springframework.security.core.userdetails.User(
                u.getPublicRef(),
                "",
                u.isActive(),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole().name()))
        );
    }
}
