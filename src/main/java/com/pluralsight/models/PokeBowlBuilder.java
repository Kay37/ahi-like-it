package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.SignatureBowl;
import com.pluralsight.models.enums.ToppingType;

import java.util.ArrayList;
import java.util.List;

public class PokeBowlBuilder {

    private BowlSize bowlSize;
    private Base bowlBase;
    private List<Topping> toppings = new ArrayList<>();
    private boolean lava = false;
    private SignatureBowl signatureBowl;

    public PokeBowlBuilder bowlSize(BowlSize bowlSize) {
        this.bowlSize = bowlSize;
        return this;
    }

    public PokeBowlBuilder bowlBase(Base bowlBase) {
        this.bowlBase = bowlBase;
        return this;
    }

    public PokeBowlBuilder addTopping(Topping topping) {
        toppings.add(topping);
        return this;
    }

    public PokeBowlBuilder removeTopping(ToppingType toppingToRemove) {
        toppings.removeIf(topping -> topping.getToppingType() == toppingToRemove );
        return this;
    }

    public PokeBowlBuilder lava(boolean lava) {
        this.lava = lava;
        return this;
    }

    public PokeBowlBuilder signatureBowl(SignatureBowl signatureBowl) {
        this.signatureBowl = signatureBowl;
        return this;
    }

    public List<Topping> getToppings() {
        return List.copyOf(toppings);
    }

    public PokeBowl build() {
        if (bowlSize == null) {
            throw new IllegalStateException("The bowl size must be chosen.");
        }
        if (bowlBase == null) {
            throw new IllegalStateException("The bowl base must be chosen.");
        }
        if (toppings.isEmpty()) {
            throw new IllegalStateException("A poke bowl must have at least one topping.");
        }

        if (signatureBowl == null) {
            return new PokeBowl(bowlSize, bowlBase, toppings, lava);
        } else {
            switch (signatureBowl) {
                case ONO_GRINDZ -> { return new OnoGrindz(bowlSize, bowlBase, toppings, lava); }
                case AHI_LOVER -> { return new AhiLover(bowlSize, bowlBase, toppings, lava); }
                case HAOLE -> { return new Haole(bowlSize, bowlBase, toppings, lava); }
                case KILAUEA -> { return new Kilauea(bowlSize, bowlBase, toppings, lava); }
            }
            throw new IllegalStateException("You must choose a valid signature bowl.");
        }
    }
}


