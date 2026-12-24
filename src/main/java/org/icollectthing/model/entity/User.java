package org.icollectthing.model.entity;


// Required identifier property not found for class spring
// this error was because I used jakarta id not spring id
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.icollectthing.security.Role;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Table(name="USERS")
public class User {

    private static final Logger log = LoggerFactory.getLogger(User.class);
    @Id
    private Long id;

    // important to have caps on for names
    @Column(value="USERNAME")
    private String username;
    @Column(value="EMAIL")
    private String email;

    @Column(value="PASSWORD")
    private String password;

    @Column(value="ACCOUNT_NOT_EXPIRED")
    private boolean accountNotExpired;

    @Column(value="ACCOUNT_NOT_LOCKED")
    private boolean accountNotLocked;

    @Column(value="CREDENTIAL_NOT_EXPIRED")
    private boolean credentialsNotExpired;

    @Column(value="ENABLED")
    private boolean enabled;

    @Transient
    private Set<Role> roles = new HashSet<>();

    @Transient
    // needed for persisting roles in db based on user object
    // (need to have names without "ROLE_"
    private Set<String> roleNames = new HashSet<>();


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

        this.setAccountNotExpired(true);
        this.setAccountNotLocked(true);
        this.setCredentialsNotExpired(true);
        this.setEnabled(true);
    }

    public User(String username, String email, String password,
                boolean accountNotExpired, boolean accountNotLocked,
                boolean credentialsNotExpired, boolean enabled) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.accountNotExpired = accountNotExpired;
        this.accountNotLocked = accountNotLocked;
        this.credentialsNotExpired = credentialsNotExpired;
        this.enabled = enabled;
    }

    public void setId(long id) {
        this.id = id;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public Set<String> getRoleNames() {
        return roleNames;
    }

    private void setRoleNames(Collection<String> roleNames) {
        this.roleNames = new HashSet<>(roleNames);
    }

    /**
     * Converts a collection of Strings into {@link Role}
     *
     * @param roles
     * @throws IllegalArgumentException if could not convert all values
     */
    public void setRoles(Collection<String> roles) throws IllegalArgumentException {
        this.roles = new HashSet<Role>(
                roles.stream().map(Role::valueOf).toList()
        );
        // need to keep consistent
        this.setRoleNames(roles);
    }

    public boolean isAccountNonExpired() {
        return this.accountNotExpired;
    }

    public boolean isAccountNonLocked() {
        return this.accountNotLocked;
    }

    public boolean isCredentialsNonExpired() {
        return this.credentialsNotExpired;
    }

    public boolean isEnabled() {
        return this.enabled;
    }


    public void setAccountNotExpired(boolean accountNotExpired) {
        this.accountNotExpired = accountNotExpired;
    }

    public void setAccountNotLocked(boolean accountNotLocked) {
        this.accountNotLocked = accountNotLocked;
    }

    public void setCredentialsNotExpired(boolean credentialsNotExpired) {
        this.credentialsNotExpired = credentialsNotExpired;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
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
        // check also if id is null?
        return Objects.equals(this.id, user.id) && Objects.equals(this.username, user.username)
                && Objects.equals(this.email, user.email);
    }

    @Override
    public String toString() {
        return "User{" + "id=" + this.id +
                ", name='" + this.username + '\'' +
                ", email='" + this.email + '\'' +
                ", enabled='" + this.enabled + '\'' +
                '}';
    }




}
