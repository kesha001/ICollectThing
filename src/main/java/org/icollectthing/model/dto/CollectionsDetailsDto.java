package org.icollectthing.model.dto;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;

import java.util.List;

public class CollectionsDetailsDto {
    private Collection collection;
    private User owner;
    private List<Item> items;

    public CollectionsDetailsDto() {
    }

    public CollectionsDetailsDto(Collection collection, User owner, List<Item> items) {
        this.collection = collection;
        this.owner = owner;
        this.items = items;
    }

    public Collection getCollection() {
        return collection;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

}
