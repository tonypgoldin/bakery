package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.persistence.ItemEntity;
import com.cakefactory.persistence.ItemsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatalogPersistenceAdapterTest {
    private static ItemEntity itemEntity(Long id, String name, String description, String price) {
        ItemEntity itemEntity = new ItemEntity();
        itemEntity.setSku("P_" + id);
        itemEntity.setId(id);
        itemEntity.setName(name);
        itemEntity.setDescription(description);
        itemEntity.setPrice(new BigDecimal(price));

        return itemEntity;
    }

    @Mock
    private ItemsRepository itemsRepository;

    @InjectMocks
    private CatalogPersistenceAdapter catalogPersistenceAdapter;

    @Test
    void givenPastries_whenRequested_thenPastriesLoaded() {
        when(itemsRepository.findAll()).thenReturn(Arrays.asList(
                itemEntity(101L, "Red Velvet", "Classic red velvet cake", "2.95"),
                itemEntity(102L, "Victoria Sponge", "Traditional victoria sponge", "3.95")
            ));

        List<Item> actual = catalogPersistenceAdapter.getPastries();

        assertThat(actual).hasSize(2);

        Set<String> names = actual.stream().map(Item::getName).collect(Collectors.toSet());

        assertThat(names).containsOnly("Red Velvet", "Victoria Sponge");
    }
}
