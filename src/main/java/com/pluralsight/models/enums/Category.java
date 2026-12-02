package com.pluralsight.models.enums;

import java.math.BigDecimal;

public enum Category {
    PROTEINS("Proteins", new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
            new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")),
    REGULAR_TOPPINGS("Regular Toppings", new BigDecimal("0.00"), new BigDecimal("0.00"),
            new BigDecimal("0.00"), new BigDecimal("0.00"), new BigDecimal(("0.00")), new BigDecimal("0.00")),
    PREMIUM_TOPPINGS("Premium Toppings", new BigDecimal("0.75"), new BigDecimal("1.50"),
            new BigDecimal("2.25"), new BigDecimal("0.30"), new BigDecimal("0.60"), new BigDecimal("0.90")),
    SAUCES("Sauces", new BigDecimal("0.00"), new BigDecimal("0.00"), new BigDecimal("0.00"),
            new BigDecimal("0.00"), new BigDecimal("0.00"), new BigDecimal("0.00"));

    private final String displayName;
    private final BigDecimal keikiPrice;
    private final BigDecimal regularPrice;
    private final BigDecimal bigMakuahinePrice;
    private final BigDecimal keikiExtraPrice;
    private final BigDecimal regularExtraPrice;
    private final BigDecimal bigMakuahineExtraPrice;

    Category(String displayName, BigDecimal keikiPrice, BigDecimal regularPrice, BigDecimal bigMakuahinePrice,
             BigDecimal keikiExtraPrice, BigDecimal regularExtraPrice, BigDecimal bigMakuahineExtraPrice) {
        this.displayName = displayName;
        this.keikiPrice = keikiPrice;
        this.regularPrice = regularPrice;
        this.bigMakuahinePrice = bigMakuahinePrice;
        this.keikiExtraPrice = keikiExtraPrice;
        this.regularExtraPrice = regularExtraPrice;
        this.bigMakuahineExtraPrice = bigMakuahineExtraPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getPriceForSize(BowlSize bowlSize) {
        switch (bowlSize) {
            case KEIKI:
                return keikiPrice;
            case REGULAR:
                return regularPrice;
            case BIG_MAKUAHINE:
                return bigMakuahinePrice;
            default:
                return BigDecimal.ZERO;
        }
    }

    public BigDecimal getExtraPriceForSize(BowlSize bowlSize) {
        switch (bowlSize) {
            case KEIKI:
                return keikiExtraPrice;
            case REGULAR:
                return regularExtraPrice;
            case BIG_MAKUAHINE:
                return bigMakuahineExtraPrice;
            default:
                return BigDecimal.ZERO;
        }
    }

}
