package org.icollectthing.service;

import org.icollectthing.model.entity.User;
import org.icollectthing.security.CustomUserDetails;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);
    @Autowired
    UserService userService;

    @Autowired
    RoleService roleService;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

        log.debug("HERE LOAD USER BY USERNAME BEFORE EXCEPTION");

        User user = userService.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        log.debug("HERE LOAD USER BY USERNAME AFTER EXCEPTION");

        // We retrieve users roles separatelly (the reason is jdbc modelling)
        List<Long> roleIds = userService.findUsersRoleIdsByUserId(user.getId());   ;
        List<String> foundRoles = roleService.findAllById(roleIds);

        log.debug("HERE LOAD USER BY USERNAME 38");

        user.setRoles(foundRoles);
        CustomUserDetails userDetails = new CustomUserDetails(user);

        return userDetails;
    }
}
