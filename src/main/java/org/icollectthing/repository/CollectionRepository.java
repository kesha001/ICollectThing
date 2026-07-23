package org.icollectthing.repository;

import org.icollectthing.model.entity.Collection;
import org.springframework.data.repository.CrudRepository;

public interface CollectionRepository extends CrudRepository<Collection, Long> {
}
