package com.cakefactory.services;

import com.cakefactory.domain.Item;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class InMemoryCatalog implements Catalog {
    private static final List<Item> PASTRIES = Arrays.asList(
            new Item("abcr","All Butter Croissant", "A buttery croissant", new BigDecimal("0.75")),
            new Item("ccr","Chocolate Croissant", "One for the chocolate lovers", new BigDecimal("0.95")),
            new Item("b","Fresh Baguette", "Freshly baked in store", new BigDecimal("1.60")),
            new Item("rv","Red Velvet", "The classic red velvet cake", new BigDecimal("3.95")),
            new Item("vs","Victoria Sponge", "The traditional victoria sponge", new BigDecimal("5.45")),
            new Item("cc","Carrot Cake", "A lovely cake", new BigDecimal("3.45"))
    );

    private final List<Item> items = new ArrayList<>();

    @Override
    public List<Item> getPastries() {
        if (!items.isEmpty()) { return items; }

        items.addAll(PASTRIES);

        return items;
    }
}
