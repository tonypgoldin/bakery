package com.cakefactory;

import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.services.Catalog;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(IndexController.class)
class IndexControllerWebTest {
    private static Sku sku(String value) { return Sku.valueOf(value).get(); }

    @MockBean
    private Catalog catalog;

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("index page returns the landing page")
    void returnsLandingPage() throws Exception {
        final List<Item> pastries = Arrays.asList(
            new Item(sku("PASTRY_101"), "abcr","All Butter Croissant", "A buttery croissant", new BigDecimal("0.75")),
            new Item(sku("PASTRY_102"),"ccr","Chocolate Croissant", "One for the chocolate lovers", new BigDecimal("0.95")),
            new Item(sku("PASTRY_103"),"b","Fresh Baguette", "Freshly baked in store", new BigDecimal("1.60")),
            new Item(sku("PASTRY_104"),"rv","Red Velvet", "The classic red velvet cake", new BigDecimal("3.95")),
            new Item(sku("PASTRY_105"),"vs","Victoria Sponge", "The traditional victoria sponge", new BigDecimal("5.45")),
            new Item(sku("PASTRY_106"),"cc","Carrot Cake", "A lovely cake", new BigDecimal("3.45"))
        );

        when(catalog.getPastries()).thenReturn(pastries);

        mockMvc.perform(MockMvcRequestBuilders.get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpectAll(content().string(containsString("Victoria Sponge")))
                .andExpectAll(content().string(containsString("Carrot Cake")))
                .andExpectAll(content().string(containsString("Red Velvet")))
                .andExpectAll(content().string(containsString("Chocolate Croissant")))
                .andExpectAll(content().string(containsString("All Butter Croissant")))
                .andExpectAll(content().string(containsString("Fresh Baguette")))
                .andExpect(content().string(containsString("Cake Factory"))).andDo(print());
    }
}
