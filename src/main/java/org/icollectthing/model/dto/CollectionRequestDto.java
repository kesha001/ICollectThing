package org.icollectthing.model.dto;

public record CollectionRequestDto(
        String name,
        String description,
        Long ownerId
){

}
