package com.pluralsight.models.enums;

import java.math.BigDecimal;

import static com.pluralsight.models.enums.Category.*;

public enum ToppingType {
    AHI("Ahi (Tuna)", PROTEINS),
    SPICY_AHI("Spicy Ahi (Spicy Tuna)", PROTEINS),
    SALMON("Salmon", PROTEINS),
    SHOYU_TAKO("Shoyu Tako (Octopus)", PROTEINS),
    GARLIC_SHRIMP("Garlic Shrimp", PROTEINS),
    HULI_HULI_CHICKEN("Huli Huli Chicken", PROTEINS),
    AVOCADO("Avocado", PREMIUM_TOPPINGS),
    CRAB_SALAD("Crab Salad", PREMIUM_TOPPINGS),
    MASAGO("Masago (Orange Roe)", PREMIUM_TOPPINGS),
    MACADAMIA_CRUNCH("Macadamia Crunch", PREMIUM_TOPPINGS),
    GREEN_ONION("Green Onion", REGULAR_TOPPINGS),
    CUCUMBER("Cucumber", REGULAR_TOPPINGS),
    EDAMAME("Edamame", REGULAR_TOPPINGS),
    PINEAPPLE("Pineapple", REGULAR_TOPPINGS),
    FURIKAKE("Furikake", REGULAR_TOPPINGS),
    WASABI("Wasabi", REGULAR_TOPPINGS),
    ROASTED_NORI("Roasted Nori", REGULAR_TOPPINGS),
    SHOYU("Shoyu", SAUCES),
    SPICY_MAYO("Spicy Mayo", SAUCES),
    PONZU("Ponzu", SAUCES);

    private final String displayName;
    private final Category category;

    ToppingType(String displayName, Category category) {
        this.displayName = displayName;
        this.category = category;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Category getCategory() {
        return category;
    }
}
