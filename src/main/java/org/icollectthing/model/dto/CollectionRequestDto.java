package org.icollectthing.model.dto;

import java.util.Objects;

public record CollectionRequestDto(
        String name,
        String description,
        Long ownerId
){

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CollectionRequestDto that)) return false;
        return Objects.equals(name, that.name) && Objects.equals(ownerId, that.ownerId) && Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ownerId);
    }
}
