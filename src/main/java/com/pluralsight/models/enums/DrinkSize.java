package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum DrinkSize {
    SMALL("Small", new BigDecimal("2.50")),
    MEDIUM("Medium", new BigDecimal("4.50")),
    LARGE("Large", new BigDecimal("6.50"));

    private final String displayName;
    private final BigDecimal drinkPrice;

    DrinkSize(String displayName, BigDecimal drinkPrice) {
        this.displayName = displayName;
        this.drinkPrice = drinkPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getDrinkPrice() {
        return drinkPrice;
    }
}
