package com.pluralsight.models;

import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.models.enums.ToppingType;

import java.util.List;

public class OnoGrindz extends PokeBowl {

    public static final List<ToppingType> DEFAULT_TOPPINGS =
            List.of(ToppingType.AHI, ToppingType.SALMON, ToppingType.GREEN_ONION, ToppingType.EDAMAME,
                    ToppingType.CUCUMBER, ToppingType.PONZU, ToppingType.AVOCADO, ToppingType.CRAB_SALAD);

    public OnoGrindz(BowlSize bowlSize, Base bowlBase, List<Topping> toppings, boolean lava) {
        super(bowlSize.getDisplayName() +  " Ono Grindz", bowlSize, bowlBase, toppings, lava);
    }

}
