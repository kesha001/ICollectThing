package org.icollectthing.model.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Objects;

@Table(name="ITEMS")
public class Item {

    @Id
    private Long id;

    @Column("NAME")
    private String name;

    @Column("DESCRIPTION")
    private String description;

    @Column("OWNER")
    private AggregateReference<User, Long> owner;

    @Column("COLLECTION")
    private AggregateReference<Collection, Long> collection;



    public Item(String name, String description, AggregateReference<User, Long> owner,
                AggregateReference<Collection, Long> collection) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.collection = collection;
    }

    public Item(String name, String description, long ownerId, long collectionId) {
        this.name = name;
        this.description = description;
        this.owner = AggregateReference.<User, Long>to(ownerId);;
        this.collection = AggregateReference.<Collection, Long>to(collectionId);;
    }

    public AggregateReference<User, Long> getOwner() {
        return owner;
    }

    public Item() {
    }

    // TODO: DO I NEED TO HAVE POSSIBLITY TO SETT OWNER AS NULL?
    public void setOwner(AggregateReference<User, Long> owner) {
        this.owner = owner;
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

    public AggregateReference<Collection, Long> getCollection() {
        return collection;
    }

    // TODO: DO I NEED TO HAVE POSSIBLITY TO SETT COLLECTION AS NULL?
    public void setCollection(AggregateReference<Collection, Long> collection) {
        this.collection = collection;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", description='" + description + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(id, item.id) && Objects.equals(name, item.name) && Objects.equals(description, item.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description);
    }
}
