package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum MusubiType {
    CLASSIC("Spam Musubi", new BigDecimal("3.00")),
    TERIYAKI("Teriyaki Musubi", new BigDecimal("4.50")),
    EGG("Egg Musubi", new BigDecimal("2.00"));

    private final String displayName;
    private final BigDecimal musubiPrice;

    MusubiType(String displayName, BigDecimal musubiPrice) {
        this.displayName = displayName;
        this.musubiPrice = musubiPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getMusubiPrice() {
        return musubiPrice;
    }
}
