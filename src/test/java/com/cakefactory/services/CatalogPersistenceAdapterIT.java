package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.persistence.ItemEntity;
import com.cakefactory.persistence.TestDatabaseConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("local")
@SpringBootTest
@Testcontainers
@Import(TestDatabaseConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CatalogPersistenceAdapterIT {
    private static ItemEntity itemEntity(Long id, String name, String description, String price) {
        ItemEntity itemEntity = new ItemEntity();
        itemEntity.setSku("P_" + id);
        itemEntity.setId(id);
        itemEntity.setName(name);
        itemEntity.setDescription(description);
        itemEntity.setPrice(new BigDecimal(price));

        return itemEntity;
    }

    @Autowired
    private CatalogPersistenceAdapter catalogPersistenceAdapter;

    @Test
    void givenPastries_whenRequested_thenPastriesLoaded() {
        List<Item> actual = catalogPersistenceAdapter.getPastries();

        assertThat(actual).isNotEmpty();

        Set<String> names = actual.stream().map(Item::getName).collect(Collectors.toSet());

        assertThat(names).contains("Red Velvet", "Victoria Sponge", "Carrot Cake", "Fresh Baguette", "All Butter Croissant", "Chocolate Croissant");

        Optional<Item> found = actual.stream().filter(i -> "PASTRY_101".equals(i.getSku())).findFirst();
        assertThat(found).isPresent();
    }
}
