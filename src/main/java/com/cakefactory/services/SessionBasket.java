package com.cakefactory.services;

import com.cakefactory.domain.Basket;
import com.cakefactory.domain.Item;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SessionBasket implements Basket {
    private final List<Item> items;

    public SessionBasket() {
        this.items = new ArrayList<>();
    }

    @Override
    public void addItem(Item item) {
        this.items.add(item);
    }

    @Override
    public List<Item> getItems() {
        return items;
    }
}
