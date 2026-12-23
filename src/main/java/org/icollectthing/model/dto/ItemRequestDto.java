package org.icollectthing.model.dto;

import java.util.Objects;

public record ItemRequestDto(
        String name,
        String description,
        Long ownerId,
        Long collectionId
) {
    // this equality check can potentially be bad (potential bug), but I do it for tests now and I dont see other
    // places where I would need to check equality of dto
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemRequestDto that)) return false;
        return Objects.equals(name, that.name) && Objects.equals(ownerId, that.ownerId) && Objects.equals(collectionId, that.collectionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ownerId, collectionId);
    }
}
