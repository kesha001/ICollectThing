package org.icollectthing.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class UserRegisterDto {

    @NotNull
    @NotBlank(message = "Username is mandatory")
    private String username;

    @NotNull
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotNull
    @NotBlank(message = "Password is mandatory")
    private String passwordRaw;

    @NotNull
    @NotBlank(message = "Confirming password is mandatory")
    private String passwordRawConfirm;

    public UserRegisterDto(String username, String email, String passwordRaw, String passwordRawConfirm) {
        this.username = username;
        this.email = email;
        this.passwordRaw = passwordRaw;
        this.passwordRawConfirm = passwordRawConfirm;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordRaw() {
        return passwordRaw;
    }

    public void setPasswordRaw(String passwordRaw) {
        this.passwordRaw = passwordRaw;
    }

    public String getPasswordRawConfirm() {
        return passwordRawConfirm;
    }

    public void setPasswordRawConfirm(String passwordRawConfirm) {
        this.passwordRawConfirm = passwordRawConfirm;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UserRegisterDto that)) return false;
        return Objects.equals(username, that.username) && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, email);
    }
}
