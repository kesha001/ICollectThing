package org.icollectthing.model.dto;

import org.icollectthing.model.entity.User;

public record UserDto(
        String username,
        String email
) {

    public UserDto(User userEntity) {
        this(userEntity.getUsername(), userEntity.getEmail());
    }
}
