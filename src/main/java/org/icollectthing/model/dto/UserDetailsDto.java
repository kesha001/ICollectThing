package org.icollectthing.model.dto;

import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;

import java.util.List;


/**
 * This dto is for displaying both user details
 * and their items
 * todo: make collections that contain items
 */
public class UserDetailsDto {

    private User user;
    private List<Item> items;


    public UserDetailsDto() {
    }

    public UserDetailsDto(User user, List<Item> items) {
        this.user = user;
        this.items = items;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }


}
