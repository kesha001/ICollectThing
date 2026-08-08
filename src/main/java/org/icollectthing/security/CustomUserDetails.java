package org.icollectthing.security;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

import org.icollectthing.model.entity.User;


public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        // TODO: CHANGE
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // TODO: CHANGE
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // TODO: CHANGE
        return true;
    }

    @Override
    public boolean isEnabled() {
        // TODO: CHANGE
        return true;
    }
}
