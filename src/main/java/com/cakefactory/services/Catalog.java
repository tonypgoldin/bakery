package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;

import java.util.List;
import java.util.Optional;

public interface Catalog {
    List<Item> getPastries();

    Optional<Item> findBySku(Sku sku);
}
