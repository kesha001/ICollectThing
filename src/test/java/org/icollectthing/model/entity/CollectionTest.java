package org.icollectthing.model.entity;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito.*;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import org.springframework.data.jdbc.core.mapping.AggregateReference;

public class CollectionTest {

    private Collection testCollection;

    @BeforeEach
    public void setUp() {
        String name = "testname";
        String description = "testdesc";
        long ownerId = 69;

        this.testCollection = new Collection(name, description, ownerId);

    }

    @Test
    @Tag("fast")
    public void testInitializationWithCorrectConstructor() {
        String name = "testname";
        String description = "testdesc";
        long ownerId = 69;
        AggregateReference<User, Long> ownerReference = AggregateReference.to(ownerId);

        Collection collectionWithOwnerId = new Collection(name, description, ownerId);
        Collection collectionWithReference = new Collection(name, description, ownerReference);

        assertEquals(ownerReference, collectionWithOwnerId.getOwner(),
                "the Owner is correct when initialized with reference");
        assertEquals(ownerReference, collectionWithReference.getOwner(),
                "the Owner is correct when initialized with id");

        assertEquals(name, collectionWithReference.getName(), "Name is correct");
        assertEquals(description, collectionWithReference.getDescription(), "Description is correct");
    }
}
