package com.cakefactory.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("local")
@DataJpaTest
@Import(TestDatabaseConfiguration.class)
@Sql(
    scripts = "/sql/schema.sql",
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ItemRepositoryIT {
    @Autowired
    private ItemsRepository itemsRepository;

    @Test
    void givenItem_whenSaved_thenItemIsSaved() {
        ItemEntity item = new ItemEntity();
        item.setName("Fresh Baguette");
        item.setCode("b");
        item.setDescription("Freshly baked in store!");
        item.setPrice(new BigDecimal("1.25"));
        item.setCreatedAt(LocalDateTime.now());

        ItemEntity actual = itemsRepository.save(item);

        assertThat(actual.getId()).isNotNull();
    }
}
