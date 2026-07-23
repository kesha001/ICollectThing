package org.icollectthing.repository;

import org.icollectthing.model.entity.Item;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ItemRepository extends CrudRepository<Item, Long> {

    public List<Item> findByOwner(Long userId);
}
