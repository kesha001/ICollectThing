package org.icollectthing.service;

import org.icollectthing.model.entity.Item;
import org.icollectthing.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> findItemsByUserId(Long userId) {
        return itemRepository.findByOwner(userId);
    }
}
