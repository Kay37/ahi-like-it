package com.pluralsight.models.enums;

import java.math.BigDecimal;

import static com.pluralsight.models.enums.Category.*;

public enum ToppingType {
    AHI("Ahi (Tuna)", new BigDecimal("1.00"), PROTEINS),
    SPICY_AHI("Spicy Ahi (Spicy Tuna)", new BigDecimal("1.00"), PROTEINS),
    SALMON("Salmon", new BigDecimal("1.00"), PROTEINS),
    SHOYU_TAKO("Shoyu Tako (Octopus)", new BigDecimal("1.00"), PROTEINS),
    GARLIC_SHRIMP("Garlic Shrimp", new BigDecimal("1.00"), PROTEINS),
    HULI_HULI_CHICKEN("Huli Huli Chicken", new BigDecimal("0.50"), PROTEINS),
    AVOCADO("Avocado", new BigDecimal("1.50"), PREMIUM_TOPPINGS),
    CRAB_SALAD("Crab Salad", new BigDecimal("1.50"), PREMIUM_TOPPINGS),
    MASAGO("Masago (Orange Roe)", new BigDecimal("1.50"), PREMIUM_TOPPINGS),
    MACADAMIA_CRUNCH("Macadamia Crunch", new BigDecimal("1.50"), PREMIUM_TOPPINGS),
    GREEN_ONION("Green Onion", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    CUCUMBER("Cucumber", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    EDAMAME("Edamame", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    PINEAPPLE("Pineapple", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    FURIKAKE("Furikake", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    WASABI("Wasabi", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    ROASTED_NORI("Roasted Nori", new BigDecimal("0.00"), REGULAR_TOPPINGS),
    SHOYU("Shoyu", new BigDecimal("0.00"), SAUCES),
    SPICY_MAYO("Spicy Mayo", new BigDecimal("0.00"), SAUCES),
    PONZU("Ponzu", new BigDecimal("0.00"), SAUCES);

    private final String displayName;
    private final BigDecimal basePrice;
    private final Category category;

    ToppingType(String displayName, BigDecimal basePrice, Category category) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.category = category;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public Category getCategory() {
        return category;
    }
}
