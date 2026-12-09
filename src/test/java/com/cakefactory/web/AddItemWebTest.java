package com.cakefactory.web;

import com.cakefactory.domain.Basket;
import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.services.Catalog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static java.util.Collections.singletonList;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BasketCommandController.class)
class AddItemWebTest {
    private static ItemResource itemResource(String sku, String code, String name, String description, String price) {
        return new ItemResource(sku, code, name, description, new BigDecimal(price));
    }

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private Basket basket;

    @MockBean
    private Catalog catalog;

    private MockHttpSession session;

    @BeforeEach
    void setup() {
        this.session = new MockHttpSession();
        List<ItemResource> items = Arrays.asList(
            itemResource("PASTRY_101", "abc", "All Butter Croissant", "Buttery taste!", "2.45"),
            itemResource("PASTRY_102", "cc", "Chocolate Croissant", "Lots of dark chocolate!", "2.75")
        );

        session.setAttribute("pastries", items);
    }

    @Test
    void givenAUser_whenTheyWantToAddAnItem_thenItemIsAddedToBasket() {
        Optional<Sku> sku = Sku.valueOf("PASTRY_101");

        Optional<Item> item = sku.map(s -> new Item(s, "cc", "Chocolate Croissant", "Very chocolatey!", new BigDecimal("1.25")));

        item.ifPresent(i -> doNothing().when(basket).addItem(i));

        item.ifPresent(i -> when(basket.getItems()).thenReturn(singletonList(i)));

        sku.ifPresent(s -> when(catalog.findBySku(s)).thenReturn(item));

        sku.ifPresent(s -> {
            try {
                mockMvc.perform(post("/basket/" + s.getIdentifier())
                        .session(session)
                        .contentType(MediaType.APPLICATION_JSON))
                        .andExpect(status().isCreated())
                        .andExpect(view().name("index"))
                        .andExpect(model().attribute("totalItems", 1))
                        .andDo(print());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        sku.ifPresent(s -> verify(catalog).findBySku(s));
        item.ifPresent(i -> verify(this.basket).addItem(i));
    }

    @Test
    void givenAUser_whenTheItemDoesNotExist_thenNoItemIsAddedToBasket() {
        Optional<Sku> sku = Sku.valueOf("PASTRY_101");

        sku.ifPresent(s -> when(catalog.findBySku(s)).thenReturn(Optional.empty()));

        sku.ifPresent(s -> {
            try {
                mockMvc.perform(post("/basket/" + s.getIdentifier())
                        .contentType(MediaType.APPLICATION_JSON))
                        .andExpect(status().isNotFound())
                        .andDo(print());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        sku.ifPresent(s -> verify(catalog).findBySku(s));
        verify(basket, never()).addItem(any(Item.class));
    }

    @Test
    void givenAUser_whenSkuIsInvalid_thenItemIsNotAddedToBasket() throws Exception {
        String sku = "PASTR$Y_P)101";

        mockMvc.perform(post("/basket/" + sku, sku)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andDo(print());

        verify(catalog, never()).findBySku(any(Sku.class));
        verify(basket, never()).addItem(any(Item.class));
    }
}
