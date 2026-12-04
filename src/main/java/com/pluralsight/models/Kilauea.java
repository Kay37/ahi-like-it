package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.ToppingType;

import java.util.List;

public class Kilauea extends PokeBowl {

    public static final List<ToppingType> DEFAULT_TOPPINGS =
            List.of(ToppingType.SALMON, ToppingType.SPICY_AHI, ToppingType.CUCUMBER, ToppingType.FURIKAKE,
                    ToppingType.SPICY_MAYO, ToppingType.CRAB_SALAD);

    public Kilauea(BowlSize bowlSize, Base bowlBase, List<Topping> toppings, boolean lava) {
        super(bowlSize.getDisplayName() +  " Kilauea", bowlSize, bowlBase, toppings, lava);
    }

}
