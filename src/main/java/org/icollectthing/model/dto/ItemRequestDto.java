package org.icollectthing.model.dto;

public record ItemRequestDto(
        String name,
        String description,
        Long ownerId,
        Long collectionId
) {
}
