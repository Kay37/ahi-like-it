package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum Category {
    PROTEINS("Proteins", new BigDecimal("1.00")),
    REGULAR_TOPPINGS("Regular Toppings", new BigDecimal("1.00")),
    PREMIUM_TOPPINGS("Premium Toppings", new BigDecimal("1.50")),
    SAUCES("Sauces", new BigDecimal("0.00"));

    private final String displayName;
    private final BigDecimal extraCost;

    Category(String displayName, BigDecimal extraCost) {
        this.displayName = displayName;
        this.extraCost = extraCost;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getExtraCost() {
        return extraCost;
    }
}
