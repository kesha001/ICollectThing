package org.icollectthing.service;

import org.icollectthing.model.dto.CollectionRequestDto;
import org.icollectthing.model.dto.CollectionsDetailsDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.repository.CollectionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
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

    public Collection createCollectionInstance(CollectionRequestDto newCollection) {
        return new Collection(
                newCollection.name(),
                newCollection.description(),
                AggregateReference.<User, Long>to(newCollection.ownerId())
            );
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

    public Collection updateCollection(Long collectionId, CollectionRequestDto updatedCollection) {
        Collection existingCollection = collectionRepository.findById(collectionId).orElse(null);

        if (existingCollection == null) {
            return null;
        }

        existingCollection.setName(updatedCollection.name());
        existingCollection.setDescription(updatedCollection.description());

        return collectionRepository.save(existingCollection);
    }

    public void deleteCollection(Long collectionId) {
        collectionRepository.deleteById(collectionId);
    }


}
