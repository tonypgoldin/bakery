package com.cakefactory.web;

import com.cakefactory.domain.Basket;
import com.cakefactory.domain.Item;
import com.cakefactory.domain.Sku;
import com.cakefactory.services.Catalog;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@RequestMapping("/basket")
@SessionAttributes("pastries")
public class BasketCommandController {
    private static final String TOTAL_ITEMS_KEY = "totalItems";
    private static final Logger LOGGER = LoggerFactory.getLogger(BasketCommandController.class);

    private final Basket basket;
    private final Catalog catalog;

    public BasketCommandController(Basket basket, Catalog catalog) {
        this.basket = basket;
        this.catalog = catalog;
    }

    @PostMapping("/{itemSku}")
    public ModelAndView addItem(@PathVariable("itemSku") String itemSku, ModelAndView modelAndView, HttpServletResponse servletResponse) {
        LOGGER.debug("Received request to add item {} to basket", itemSku);

        Optional<Sku> key = Sku.valueOf(itemSku);
        if (key.isEmpty()) {
            servletResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return updateModelAndView(modelAndView);
        }

        Optional<Item> found = key.flatMap(catalog::findBySku);
        if  (found.isEmpty()) {
            servletResponse.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return updateModelAndView(modelAndView);
        }

        Optional<ModelAndView> result = found.map(i -> {
            basket.addItem(i);
            servletResponse.setStatus(HttpServletResponse.SC_CREATED);
            return updateModelAndView(modelAndView);
        });

        if (result.isEmpty()) { return updateModelAndView(modelAndView); }

        return result.get();
    }

    private ModelAndView updateModelAndView(ModelAndView modelAndView) {
        modelAndView.setViewName("index");
        return modelAndView.addObject(TOTAL_ITEMS_KEY, basket.getItems().size());
    }
}
