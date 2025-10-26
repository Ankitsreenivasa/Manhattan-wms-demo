package com.proj.manhattanwmsdemo.service;

import com.proj.manhattanwmsdemo.entity.Item;
import com.proj.manhattanwmsdemo.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id " + id));
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public Item updateItem(Long id, Item updatedItem) {
        Item item = getItemById(id);
        item.setName(updatedItem.getName());
        item.setSku(updatedItem.getSku());
        item.setLocation(updatedItem.getLocation());
        item.setQuantity(updatedItem.getQuantity());
        return itemRepository.save(item);
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}