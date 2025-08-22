package com.fpl.lab5.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.fpl.lab5.model.Item;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@SessionScope
@Service
public class ShoppingCartService {
    private final Map<Integer, Item> map = new HashMap<>();

    public Item add(Integer id) {
        if (map.containsKey(id)) {
            Item existingItem = map.get(id);
            existingItem.setQuantity(existingItem.getQuantity() + 1);
            return existingItem;
        } else {
            Item newItem = new Item(id, "Product " + id, 100.0, 1);
            map.put(id, newItem);
            return newItem;
        }
    }

    public void remove(Integer id) {
        map.remove(id);
    }

    public Item update(Integer id, int qty) {
        if (map.containsKey(id)) {
            if (qty <= 0) {
                map.remove(id);
                return null;
            } else {
                Item item = map.get(id);
                item.setQuantity(qty);
                return item;
            }
        }
        return null;
    }

    public void clear() {
        map.clear();
    }

    public Collection<Item> getItems() {
        return map.values();
    }

    public int getCount() {
        return map.values().stream()
                .mapToInt(Item::getQuantity)
                .sum();
    }

    public double getAmount() {
        return map.values().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}
