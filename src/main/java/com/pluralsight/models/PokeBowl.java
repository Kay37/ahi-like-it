package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;

import java.math.BigDecimal;
import java.util.List;

public class PokeBowl extends MenuItem {

    private final BowlSize size;
    private final Base bowlBase;
    private final List<Topping> toppings;
    private final boolean lava;

    //! Step-by-step Poke Bowl constructor! All it does is supply a default PokeBowl name (to fall back on), and then
    //! we call to the Signature Bowl Constructor for the name and all the fields. This is constructor chaining!
    public PokeBowl(BowlSize size, Base bowlBase, List<Topping> toppings, boolean lava) {
        this(size.getDisplayName() + " Poke Bowl", size, bowlBase, toppings, lava);
    }

    //! Signature Bowl Constructor. Subclasses pass their own name here instead of resorting to the default one.
    public PokeBowl(String name, BowlSize size, Base bowlBase, List<Topping> toppings, boolean lava) {
        super(name);
        this.size = size;
        this.bowlBase = bowlBase;
        this.toppings = List.copyOf(toppings);
        this.lava = lava;
    }

    public BowlSize getSize() {
        return size;
    }

    public Base getBowlBase() {
        return bowlBase;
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

    @Override
    public String getDescription() {
        String description = getName() + "\n     Base: " + getBowlBase().getDisplayName();
        for (Topping topping : toppings) {
            if (topping.hasExtra()) {
                description += "\n     " + topping.getToppingType().getCategory().getDisplayName() +
                        ": " + topping.getToppingType().getDisplayName() + " (extra)";
            } else {
                description += "\n     " + topping.getToppingType().getCategory().getDisplayName() +
                        ": " + topping.getToppingType().getDisplayName();
            }
        }
        if (isLava()) {
            description += "\n     Make It Lava";
        }
        return description;
    }
}
