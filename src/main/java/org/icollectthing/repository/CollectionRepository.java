package org.icollectthing.repository;

import org.icollectthing.model.entity.Collection;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CollectionRepository extends CrudRepository<Collection, Long> {

    public List<Collection> findByOwner(Long userId);

}
