package org.icollectthing.model.entity;


// Required identifier property not found for class spring
// this error was because I used jakarta id not spring id
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Table(name="USERS")
public class User {

    @Id
    private Long id;

    // important to have caps on for names
    @Column(value="USERNAME")
    private String username;
    @Column(value="EMAIL")
    private String email;

    @Column(value="PASSWORD")
    private String password;

    public User() {}

    public User(String username, String email){
        this.username = username;
        this.email = email;
    }

    // TODO: POSSIBILITY TO CHANGE EMAIL?
    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

    public @Nullable String getPassword() {
        return password;
    }

    public @NullMarked String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.username, this.email);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;
        if (!(o instanceof User))
            return false;
        User user = (User) o;
        return Objects.equals(this.id, user.id) && Objects.equals(this.username, user.username)
                && Objects.equals(this.email, user.email);
    }

    @Override
    public String toString() {
        return "User{" + "id=" + this.id + ", name='" + this.username + '\'' + ", email='" + this.email + '\'' + '}';
    }


}
