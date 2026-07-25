package org.icollectthing.model.dto;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.User;

import java.util.List;


/**
 * This dto is for displaying both user details
 * and their collections
 * todo: make collections that contain collections
 */
public class UsersCollectionsDto {

    private User user;
    private List<Collection> collections;


    public UsersCollectionsDto() {
    }

    public UsersCollectionsDto(User user, List<Collection> collections) {
        this.user = user;
        this.collections = collections;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Collection> getCollections() {
        return collections;
    }

    public void setCollections(List<Collection> collections) {
        this.collections = collections;
    }


}
