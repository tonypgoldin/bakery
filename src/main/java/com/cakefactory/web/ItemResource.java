package com.cakefactory.web;

import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;

@Value
@AllArgsConstructor
public class ItemResource {
    String sku;
    String code;
    String name;
    String description;
    BigDecimal price;
}
