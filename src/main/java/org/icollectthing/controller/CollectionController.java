package org.icollectthing.controller;


import org.icollectthing.model.dto.CollectionRequestDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.service.CollectionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    private static final Logger log = LoggerFactory.getLogger(CollectionController.class);
    @Autowired
    private CollectionService collectionService;
//
//    @GetMapping("/{collectionId}")
//    public ResponseEntity<Collection> getCollection(@PathVariable Long collectionId) {
//        Collection collection = collectionRepository.findById(collectionId).orElse(null);
//
//        if (collection == null) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//        return new ResponseEntity<Collection>(collection, HttpStatus.OK);
//    }

    @GetMapping("/")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Collection>> getCollections() {
        List<Collection> collections = collectionService.findAllCollections();

        return new ResponseEntity<List<Collection>>(collections, HttpStatus.OK);
    }

    @GetMapping("/{collectionId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Collection> getCollectionById(@PathVariable Long collectionId) {
        Collection collection = collectionService.findCollectionById(collectionId);

        if (collection == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Collection>(collection, HttpStatus.OK);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Collection> createCollection(@RequestBody CollectionRequestDto newCollection) {

//         Parse dto to actual object
        Collection newCollectionParsed = new Collection(
                newCollection.name(),
                newCollection.description(),
                AggregateReference.<User, Long>to(newCollection.ownerId())
        );

        Collection createdCollection = collectionService.createCollection(newCollectionParsed);

        if (createdCollection == null) {

            // TODO: add actual message in response mb with  HttpHeaders headers = new HttpHeaders();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<Collection>(createdCollection, HttpStatus.OK);
    }

    @PutMapping("/{collectionId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Collection> updateCollection(@PathVariable Long collectionId,
                                                       @RequestBody Collection collection) {
        Collection updatedCollection = collectionService.updateCollection(collectionId, collection);

        // TODO BETTER HANDLING?
        if (updatedCollection == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Collection>(updatedCollection, HttpStatus.OK);
    }

    @DeleteMapping("/{collectionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCollection(@PathVariable Long collectionId) {
        collectionService.deleteCollection(collectionId);
    }
}
