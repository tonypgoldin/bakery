package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.persistence.ItemEntity;
import com.cakefactory.persistence.ItemsRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CatalogPersistenceAdapter implements Catalog {
    private static Item item(ItemEntity entity) {
        return new Item(entity.getSku(), entity.getCode(), entity.getName(), entity.getDescription(), entity.getPrice());
    }

    private final ItemsRepository itemsRepository;

    public CatalogPersistenceAdapter(ItemsRepository itemsRepository) {
        this.itemsRepository = itemsRepository;
    }

    @Override
    public List<Item> getPastries() {
        List<ItemEntity> entities = itemsRepository.findAll();

        return entities.stream().map(CatalogPersistenceAdapter::item).toList();
    }
}
