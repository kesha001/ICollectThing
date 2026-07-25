package org.icollectthing.service;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.repository.CollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectionService {
    @Autowired
    private CollectionRepository collectionRepository;


    public List<Collection> findCollectionsByUserId(Long userId) {
        return collectionRepository.findByOwner(userId);
    }

    public CollectionService(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
    }
}
