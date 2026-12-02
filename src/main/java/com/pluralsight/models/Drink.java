package com.pluralsight.models;

import com.pluralsight.models.enums.DrinkFlavor;
import com.pluralsight.models.enums.DrinkSize;
import com.pluralsight.models.enums.DrinkType;

import java.math.BigDecimal;

public class Drink extends MenuItem {

    private final DrinkSize drinkSize;
    private final DrinkType drinkType;
    private final DrinkFlavor drinkFlavor;

    public Drink(DrinkSize drinkSize, DrinkType drinkType, DrinkFlavor drinkFlavor) {
        super(drinkSize.getDisplayName() + " " + drinkFlavor.getDisplayName() +
                " " + drinkType.getDisplayName());
        this.drinkSize = drinkSize;
        this.drinkType = drinkType;
        this.drinkFlavor = drinkFlavor;
    }

    public Drink(DrinkSize drinkSize, DrinkType drinkType) {
        super(drinkSize.getDisplayName() + " " + drinkType.getDisplayName());
        this.drinkSize = drinkSize;
        this.drinkType = drinkType;
        this.drinkFlavor = null;
    }

    public DrinkSize getDrinkSize() {
        return drinkSize;
    }

    public DrinkType getDrinkType() {
        return drinkType;
    }

    public DrinkFlavor getDrinkFlavor() {
        return drinkFlavor;
    }

    //! Polymorphism exhibited here in PokeBowl and in SpamMusubi and Drink.
    //! All 3 of these override getPrice() and create their own logic and calculation
    @Override
    public BigDecimal getPrice() {
        return drinkSize.getDrinkPrice().add(drinkType.getExtraCost());
    }
}
