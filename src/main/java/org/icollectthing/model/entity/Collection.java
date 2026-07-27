package org.icollectthing.model.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table(name = "COLLECTIONS")
public class Collection {
    @Id
    private Long id;

    @Column("NAME")
    private String name;

    @Column("DESCRIPTION")
    private String description;

    @Column("OWNER")
    private AggregateReference<User, Long> owner;

    public AggregateReference<User, Long> getOwner() {
        return owner;
    }

    public Collection(String name, String description, AggregateReference<User, Long> owner) {
        this.name = name;
        this.description = description;
        this.owner = owner;
    }

    public Collection(String name, String description, Long ownerId) {
        this.name = name;
        this.description = description;
        this.owner = AggregateReference.<User, Long>to(ownerId);
    }

    public Collection() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // TODO: DO I NEED TO HAVE POSSIBLITY TO SETT OWNER AS NULL?
    public void setOwner(AggregateReference<User, Long> owner) {
        this.owner = owner;
    }
    public void setOwner(Long ownerId) {
        this.owner = AggregateReference.<User, Long>to(ownerId);
    }

    public Long getId() {
        return id;
    }
}
