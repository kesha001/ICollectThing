package org.icollectthing.service;

import org.icollectthing.model.dto.ItemRequestDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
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

    public Item createItemInstance(ItemRequestDto newItem) {
        return new Item(
                newItem.name(),
                newItem.description(),
                AggregateReference.<User, Long>to(newItem.ownerId()),
                AggregateReference.<Collection, Long>to(newItem.collectionId())
        );
    }

    public Item createItem(Item newItem) {
        return itemRepository.save(newItem);
    }

    public Item updateItem(Long itemId, ItemRequestDto updatedItem) {
        Item existingItem = itemRepository.findById(itemId).orElse(null);

        if (existingItem == null) {
            return null;
        }

        // TODO: UPDATE ALSO OWNER AND COLLECTION?
        existingItem.setName(updatedItem.name());
        existingItem.setDescription(updatedItem.description());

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
