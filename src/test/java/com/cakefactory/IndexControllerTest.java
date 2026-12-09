package com.cakefactory;

import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.services.Catalog;
import com.cakefactory.web.ItemResource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IndexControllerTest {
    private static ItemResource itemResource(Item item) {
        return itemResource(item.getSku().getIdentifier(), item.getCode(), item.getName(), item.getDescription(), item.getPrice().toString());
    }

    private static ItemResource itemResource(String sku, String code, String name, String description, String price) {
        return new ItemResource(sku, code, name, description, new BigDecimal(price));
    }

    private static Sku sku(String value) { return Sku.valueOf(value).get(); }

    @Mock
    private Catalog catalog;

    @InjectMocks
    private IndexController controller;


    @Test
    @DisplayName("index page returns the landing page")
    void givenLandingPage_whenDirectedToHome_thenLadningPageIsDisplayed() {
        final List<Item> pastries = Arrays.asList(
            new Item(sku("PASTRY_101"), "abcr","All Butter Croissant", "A buttery croissant", new BigDecimal("0.75")),
            new Item(sku("PASTRY_102"),"ccr","Chocolate Croissant", "One for the chocolate lovers", new BigDecimal("0.95")),
            new Item(sku("PASTRY_103"),"b","Fresh Baguette", "Freshly baked in store", new BigDecimal("1.60")),
            new Item(sku("PASTRY_104"),"rv","Red Velvet", "The classic red velvet cake", new BigDecimal("3.95")),
            new Item(sku("PASTRY_105"),"vs","Victoria Sponge", "The traditional victoria sponge", new BigDecimal("5.45")),
            new Item(sku("PASTRY_106"),"cc","Carrot Cake", "A lovely cake", new BigDecimal("3.45"))
        );

        when(catalog.getPastries()).thenReturn(pastries);

        List<ItemResource> resources = pastries.stream().map(IndexControllerTest::itemResource).toList();

        ModelAndView actual = controller.index();

        assertThat(actual.getViewName()).isEqualTo("index");
        assertThat(actual.getModel()).containsEntry("pastries", resources);
    }
}
