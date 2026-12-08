package com.cakefactory.domain;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Value;

import java.math.BigDecimal;

@Value
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class Item {
    String sku;
    String code;
    String name;
    String description;
    BigDecimal price;

    @Override
    public String toString() {
        return String.format("%s (%s)", name, sku);
    }
}
