package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.persistence.ItemEntity;
import com.cakefactory.persistence.ItemsRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CatalogPersistenceAdapter implements Catalog {
    private static Optional<Item> item(ItemEntity entity) {
        Optional<Sku> sku = Sku.valueOf(entity.getSku());

        return sku.map(s -> new Item(s, entity.getCode(), entity.getName(), entity.getDescription(), entity.getPrice()));
    }

    private final ItemsRepository itemsRepository;

    public CatalogPersistenceAdapter(ItemsRepository itemsRepository) {
        this.itemsRepository = itemsRepository;
    }

    @Override
    public List<Item> getPastries() {
        List<ItemEntity> entities = itemsRepository.findAll();

        return entities.stream()
                .map(CatalogPersistenceAdapter::item)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
    }

    @Override
    public Optional<Item> findBySku(Sku sku) {
        Optional<ItemEntity> found = itemsRepository.findBySku(sku.getIdentifier());

        return found.flatMap(CatalogPersistenceAdapter::item);
    }
}
