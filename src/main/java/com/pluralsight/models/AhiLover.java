package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.ToppingType;

import java.util.List;

public class AhiLover extends PokeBowl {

    public static final List<ToppingType> DEFAULT_TOPPINGS =
            List.of(ToppingType.AHI, ToppingType.SPICY_AHI, ToppingType.CUCUMBER, ToppingType.GREEN_ONION,
                    ToppingType.PONZU, ToppingType.CRAB_SALAD, ToppingType.AVOCADO, ToppingType.ROASTED_NORI);

    public AhiLover(BowlSize bowlSize, Base bowlBase, List<Topping> toppings, boolean lava) {
        super(bowlSize.getDisplayName() +  " Ahi Lover", bowlSize, bowlBase, toppings, lava);
    }
}
