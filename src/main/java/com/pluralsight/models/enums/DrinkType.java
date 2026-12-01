package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum DrinkType {
    HAWAIIAN_MOON("Hawaiian Moon", new BigDecimal("0.00")),
    PINEAPPLE_WHIP_FLOAT("Pineapple Whip Float", new BigDecimal("2.00"));

    private final String displayName;
    private final BigDecimal extraCost;

    DrinkType(String displayName, BigDecimal extraCost) {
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
