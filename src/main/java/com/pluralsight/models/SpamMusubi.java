package com.pluralsight.models;

import java.math.BigDecimal;

public class SpamMusubi extends MenuItem {

    //! Polymorphism exhibited here in PokeBowl and in SpamMusubi and Drink.
    //! All 3 of these override getPrice() and create their own logic and calculation
    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
