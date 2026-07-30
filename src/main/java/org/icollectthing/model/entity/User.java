package org.icollectthing.model.entity;


// Required identifier property not found for class spring
// this error was because I used jakarta id not srping id
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import java.util.Objects;

@Table(name="USERS")
public class User {

    @Id
    private Long id;

    // important to have caps on for names
    @Column(value="NAME")
    private String name;
    @Column(value="EMAIL")
    private String email;

    @Column(value="PASSWORD_HASH")
    private String passwordHash;

    public User() {}

    public User(String name, String email){
        this.name = name;
        this.email = email;
    }

    // TODO: POSSIBILITY TO CHANGE EMAIL?
    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User(String name, String email, String passwordHash) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.email);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;
        if (!(o instanceof User))
            return false;
        User user = (User) o;
        return Objects.equals(this.id, user.id) && Objects.equals(this.name, user.name)
                && Objects.equals(this.email, user.email);
    }

    @Override
    public String toString() {
        return "User{" + "id=" + this.id + ", name='" + this.name + '\'' + ", email='" + this.email + '\'' + '}';
    }


}
