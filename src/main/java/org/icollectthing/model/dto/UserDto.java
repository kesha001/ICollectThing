package org.icollectthing.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.icollectthing.model.entity.User;

public record UserDto(
        @NotBlank
        String username,
        @NotBlank
        String email
) {


    @Override
    public String username() {
        return username;
    }

    @Override
    public String email() {
        return email;
    }

    public UserDto(User userEntity) {
        this(userEntity.getUsername(), userEntity.getEmail());
    }
}
