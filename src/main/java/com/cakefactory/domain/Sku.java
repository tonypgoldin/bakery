package com.cakefactory.domain;

import lombok.Value;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Value
public class Sku {
    private static Pattern SKU_REG_EXP = Pattern.compile("[A-Z][A-Z0-9_]{1,9}");

    private static final Integer MAX_LENGTH = 10;

    public static Optional<Sku> valueOf(String sku) {
        String temp = sku == null ? "" : sku.trim();

        if (temp.isBlank() || temp.length() > MAX_LENGTH) { return Optional.empty(); }

        Matcher matcher = SKU_REG_EXP.matcher(temp);
        if (!matcher.matches()) { return Optional.empty(); }

        return Optional.of(new Sku(sku));
    }

    String identifier;

    private Sku(String value) {
        this.identifier = value;
    }
}
