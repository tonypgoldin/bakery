package com.cakefactory.services;

import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.persistence.TestDatabaseConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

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
    @Autowired
    private CatalogPersistenceAdapter catalogPersistenceAdapter;

    @Test
    void givenPastries_whenRequested_thenPastriesLoaded() {
        List<Item> actual = catalogPersistenceAdapter.getPastries();

        assertThat(actual).isNotEmpty();

        Set<String> names = actual.stream().map(Item::getName).collect(Collectors.toSet());

        assertThat(names).contains("Red Velvet", "Victoria Sponge", "Carrot Cake", "Fresh Baguette", "All Butter Croissant", "Chocolate Croissant");

        Optional<Item> found = actual.stream().filter(i -> "PASTRY_101".equals(i.getSku().getIdentifier())).findFirst();
        assertThat(found).isPresent();
    }

    @Test
    void givenPastries_whenFindingBySku_thenItemIsLoaded() {
        Optional<Sku> sku = Sku.valueOf("PASTRY_102");

        Optional<Item> actual = sku.flatMap(s -> catalogPersistenceAdapter.findBySku(s));
        assertThat(actual).isPresent();

        actual.ifPresent(i -> assertThat(i.getName()).isEqualTo("Chocolate Croissant"));
    }

    @Test
    void givenNonExistantSku_whenFindingBySku_thenNoItemIsLoaded() {
        Optional<Sku> sku = Sku.valueOf("PASTRY_502");

        Optional<Item> actual = sku.flatMap(s -> catalogPersistenceAdapter.findBySku(s));
        assertThat(actual).isEmpty();
    }
}
