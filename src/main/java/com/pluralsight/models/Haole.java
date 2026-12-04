package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.ToppingType;

import java.util.List;

public class Haole extends PokeBowl {

    public static final List<ToppingType> DEFAULT_TOPPINGS =
            List.of(ToppingType.HULI_HULI_CHICKEN, ToppingType.GARLIC_SHRIMP, ToppingType.EDAMAME, ToppingType.PINEAPPLE,
                    ToppingType.SHOYU, ToppingType.AVOCADO, ToppingType.MACADAMIA_CRUNCH);

    public Haole(BowlSize bowlSize, Base bowlBase, List<Topping> toppings, boolean lava) {
        super(bowlSize.getDisplayName() +  " Haole", bowlSize, bowlBase, toppings, lava);
    }
}
