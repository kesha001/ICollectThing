package org.icollectthing.security;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.icollectthing.model.entity.User;

import org.icollectthing.security.Role;


public class CustomUserDetails implements UserDetails {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetails.class);
    private final User user;

    private Collection<? extends GrantedAuthority> authorities = new ArrayList<>();

    public CustomUserDetails(User user) {
        this.user = user;
        this.setAuthorities(); // get roles from user and set to authorities
    }

    public User getUser() {
        return user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    // made in separate method instead of doing it in getAuthorities
    // to not repeat same conversion every time get is called
    private void setAuthorities() {
        this.authorities = user.getRoles()
                .stream()
                .map(role ->
                        new SimpleGrantedAuthority(role.getValue())
                ).toList();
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
        return this.user.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.user.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return this.user.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return this.user.isEnabled();
    }
}
