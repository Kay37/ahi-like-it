package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum BowlSize {
    KEIKI(new BigDecimal("10.00"), "Keiki"),
    REGULAR(new BigDecimal("13.00"), "Regular"),
    BIG_MAKUAHINE(new BigDecimal("16.00"), "Big Makuahine");

    private final BigDecimal bowlPrice;
    private final String displayName;

    BowlSize(BigDecimal bowlPrice, String displayName) {
        this.bowlPrice = bowlPrice;
        this.displayName = displayName;
    }

    public BigDecimal getBowlPrice() {
        return bowlPrice;
    }

    public String getDisplayName() {
        return displayName;
    }
}
