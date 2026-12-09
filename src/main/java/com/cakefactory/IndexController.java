package com.cakefactory;

import com.cakefactory.domain.Item;
import com.cakefactory.services.Catalog;
import com.cakefactory.web.ItemResource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class IndexController {
    private static ItemResource itemResource(Item item) {
        return itemResource(item.getSku().getIdentifier(), item.getCode(), item.getName(), item.getDescription(), item.getPrice().toString());
    }

    private static ItemResource itemResource(String sku, String code, String name, String description, String price) {
        return new ItemResource(sku, code, name, description, new BigDecimal(price));
    }

    private final Catalog catalog;

    public IndexController(Catalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/")
    ModelAndView index() {
        List<Item> pastries = catalog.getPastries();
        List<ItemResource> resources = pastries.stream().map(IndexController::itemResource).toList();

        ModelAndView mav = new ModelAndView("index");

        mav.addObject("pastries", resources);
        mav.addObject("totalItems", 0);

        return mav;
    }
}