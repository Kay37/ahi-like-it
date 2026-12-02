package com.pluralsight.models;

import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.ToppingType;

import java.math.BigDecimal;

public class Topping implements Priceable {

    private final BowlSize bowlSize;

    private final ToppingType toppingType;

    private final boolean hasExtra;

    public Topping(BowlSize bowlSize, ToppingType toppingType, boolean hasExtra) {
        this.bowlSize = bowlSize;
        this.toppingType = toppingType;
        this.hasExtra = hasExtra;
    }

    public ToppingType getToppingType() {
        return toppingType;
    }

    public boolean hasExtra() {
        return hasExtra;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

        price = price.add(toppingType.getCategory().getPriceForSize(bowlSize));
        if (hasExtra) {
            price = price.add(toppingType.getCategory().getExtraPriceForSize(bowlSize));
        }
        return price;
    }
}
