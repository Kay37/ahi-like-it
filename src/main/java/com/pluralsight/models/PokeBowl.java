package com.pluralsight.models;

import java.math.BigDecimal;

public class PokeBowl extends MenuItem {

    public PokeBowl(String name) {
        super(name);
    }

    //! Polymorphism exhibited here in PokeBowl and in SpamMusubi and Drink.
    //! All 3 of these override getPrice() and create their own logic and calculation.
    @Override
    public BigDecimal getPrice() {
        //! placeholder for now
        return null;
    }
}
