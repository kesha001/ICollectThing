package org.icollectthing.service;

import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.Item;
import org.icollectthing.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> findAllItems() {
        List<Item> res = new ArrayList<>();
        itemRepository.findAll().forEach(res::add);

        return res;
    }

    public List<Item> findItemsByUserId(Long userId) {
        return itemRepository.findByOwner(userId);
    }

    public Item createItem(Item newItem) {
        return itemRepository.save(newItem);
    }

    public Item updateItem(Long itemId, Item updatedItem) {
        Item existingItem = itemRepository.findById(itemId).orElse(null);

        if (existingItem == null) {
            return null;
        }

        // TODO: UPDATE ALSO OWNER AND COLLECTION?
        existingItem.setName(updatedItem.getName());
        existingItem.setDescription(updatedItem.getDescription());

        return itemRepository.save(existingItem);
    }

    public boolean deletItemById(Long itemId) {
        itemRepository.deleteById(itemId);
        return true;
    }


    public Item findItemById(Long itemId) {
        return itemRepository.findById(itemId).orElse(null);
    }
}
