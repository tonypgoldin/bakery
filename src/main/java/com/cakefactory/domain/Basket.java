package com.cakefactory.domain;

import java.util.List;

public interface Basket {
    void addItem(Item item);

    List<Item> getItems();
}
