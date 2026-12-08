/*
 * Gives Spring Security the user's login details and roles.
 */

package com.example.HospitalManagementSystem.entity;

import jakarta.persistence.Entity;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.*;

public class CustomUserDetails implements UserDetails {

    private User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    // Turn the user's roles into Spring Security authorities.
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName().name()))
                .toList();
    }

    @Override
    // Return the stored password hash.
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    @Override
    // Return the username used to sign in.
    public String getUsername() {
        return user.getUsername();
    }
}
