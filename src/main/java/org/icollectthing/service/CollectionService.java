package org.icollectthing.service;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.repository.CollectionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CollectionService {
    private static final Logger log = LoggerFactory.getLogger(CollectionService.class);
    @Autowired
    private CollectionRepository collectionRepository;

    public CollectionService(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
    }

    public List<Collection> findCollectionsByUserId(Long userId) {
        return collectionRepository.findByOwner(userId);
    }

    public List<Collection> findAllCollections() {
        List<Collection> res = new ArrayList<>();
        collectionRepository.findAll().forEach(res::add);

        return res;
    }

    public Collection findCollectionById(Long collectionId) {
        return collectionRepository.findById(collectionId).orElse(null);
    }

    public Collection createCollection(Collection collection) {
        return collectionRepository.save(collection);
    }

    public Collection updateCollection(Long collectionId, Collection updatedCollection) {
        Collection existingCollection = collectionRepository.findById(collectionId).orElse(null);

        if (existingCollection == null) {
            return null;
        }

        existingCollection.setName(updatedCollection.getName());
        existingCollection.setName(updatedCollection.getDescription());

        return collectionRepository.save(existingCollection);
    }

    public void deleteCollection(Long collectionId) {
        collectionRepository.deleteById(collectionId);
    }


}
