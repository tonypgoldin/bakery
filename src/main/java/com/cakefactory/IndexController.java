package com.cakefactory;

import com.cakefactory.domain.Item;
import com.cakefactory.services.Catalog;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class IndexController {
    private final Catalog catalog;

    public IndexController(Catalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/")
    ModelAndView index() {
        List<Item> pastries = catalog.getPastries();

        ModelAndView mav = new ModelAndView("index");

        mav.addObject("pastries", pastries);

        return mav;
    }

}