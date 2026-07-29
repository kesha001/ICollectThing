package org.icollectthing.model.dto;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;

public class ItemsDetailsDto {
    private Item item;
    private Collection collection;
    private User user;

    public ItemsDetailsDto() {
    }

    public ItemsDetailsDto(Item item, Collection collection, User user) {
        this.item = item;
        this.collection = collection;
        this.user = user;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Collection getCollection() {
        return collection;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
