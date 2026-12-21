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

public class ItemTest {

    @Test
    @Tag("fast")
    public void testInitializationWithCorrectConstructor() {
        String name = "testname";
        String description = "testdesc";
        long ownerId = 69;
        long collectionId = 67;
        AggregateReference<User, Long> ownerReference = AggregateReference.to(ownerId);
        AggregateReference<Collection, Long> collectionReference = AggregateReference.to(collectionId);

        Item item = new Item(name, description, ownerReference, collectionReference);

        assertEquals(ownerReference, item.getOwner(), "Items owner is correct reference");
        assertEquals(collectionReference, item.getCollection(), "Items collection is correct reference");
        assertEquals(name, item.getName(), "Items name is correct");
    }
}
