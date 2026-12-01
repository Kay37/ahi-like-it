package com.pluralsight.models;

import com.pluralsight.models.enums.ToppingType;

import java.math.BigDecimal;

public class Topping implements Priceable {

    private final ToppingType toppingType;

    private final boolean hasExtra;

    public Topping(ToppingType toppingType, boolean hasExtra) {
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

        price = price.add(toppingType.getBasePrice());
        if (hasExtra) {
            price = price.add(toppingType.getCategory().getExtraCost());
        }
        return price;
    }
}
