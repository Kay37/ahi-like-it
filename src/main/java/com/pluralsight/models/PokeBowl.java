package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;

import java.math.BigDecimal;
import java.util.List;

public class PokeBowl extends MenuItem {

    private final BowlSize size;
    private final Base base;
    private final List<Topping> toppings;
    private final boolean lava;

    public PokeBowl(BowlSize size, Base base, List<Topping> toppings, boolean lava) {
        super(size.getDisplayName() + " Poke Bowl");
        this.size = size;
        this.base = base;
        this.toppings = List.copyOf(toppings);
        this.lava = lava;
    }

    public BowlSize getSize() {
        return size;
    }

    public Base getBase() {
        return base;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean isLava() {
        return lava;
    }

    //! Polymorphism exhibited here in PokeBowl and in SpamMusubi and Drink.
    //! All 3 of these override getPrice() and create their own logic and calculation.
    @Override
    public BigDecimal getPrice() {
        BigDecimal price = size.getBowlPrice();
        price = price.add(toppings.stream().map(Topping::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add));
        return price;
    }
}
