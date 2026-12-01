package com.pluralsight.models;

import com.pluralsight.models.enums.MusubiType;

import java.math.BigDecimal;

public class SpamMusubi extends MenuItem {

    private final MusubiType musubiType;

    public SpamMusubi(MusubiType musubiType) {
        super(musubiType.getDisplayName());
        this.musubiType = musubiType;
    }

    public MusubiType getMusubiType() {
        return musubiType;
    }

    //! Polymorphism exhibited here in PokeBowl and in SpamMusubi and Drink.
    //! All 3 of these override getPrice() and create their own logic and calculation
    @Override
    public BigDecimal getPrice() {
        return musubiType.getMusubiPrice();
    }
}
