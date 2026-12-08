package com.cakefactory.persistence;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("local")
@DataJpaTest
@Import(TestDatabaseConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ItemRepositoryIT {
    @Autowired
    private ItemsRepository itemsRepository;

    @BeforeEach
    @Transactional
    void setUp() {
        itemsRepository.deleteAll();
    }

    @AfterEach
    public void tearDown() {
        itemsRepository.deleteAll();
    }

    @Test
    void givenItem_whenSaved_thenItemIsSaved() {
        ItemEntity item = new ItemEntity();
        item.setSku("P_101");
        item.setName("Chocolate Doughnut");
        item.setCode("cd");
        item.setDescription("Freshly baked in store!");
        item.setPrice(new BigDecimal("1.25"));
        item.setCreatedAt(LocalDateTime.now());

        ItemEntity actual = itemsRepository.save(item);

        assertThat(actual.getId()).isNotNull();
    }
}
