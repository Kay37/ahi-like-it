package com.pluralsight.models;

import com.pluralsight.models.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PokeBowlTest {

    @Test
    void pokeBowlCalculatesCorrectTotal() {
        List<Topping> toppings = List.of(
                new Topping(
                        BowlSize.BIG_MAKUAHINE,
                        ToppingType.AHI,
                        true
                ),
                new Topping(
                        BowlSize.BIG_MAKUAHINE,
                        ToppingType.AVOCADO,
                        true
                )
        );

        PokeBowl bowl = new PokeBowl(
                BowlSize.BIG_MAKUAHINE,
                Base.WHITE_RICE,
                toppings,
                false
        );

        assertEquals(
                new BigDecimal("23.65"),
                bowl.getPrice()
        );
    }

    @Test
    void lavaDoesNotIncreaseBowlPrice() {
        List<Topping> toppings = List.of(
                new Topping(
                        BowlSize.KEIKI,
                        ToppingType.AHI,
                        false
                )
        );

        PokeBowl regularBowl = new PokeBowl(
                BowlSize.KEIKI,
                Base.WHITE_RICE,
                toppings,
                false
        );

        PokeBowl lavaBowl = new PokeBowl(
                BowlSize.KEIKI,
                Base.WHITE_RICE,
                toppings,
                true
        );

        assertEquals(
                regularBowl.getPrice(),
                lavaBowl.getPrice()
        );
    }

    @Test
    void bowlDescriptionIncludesExtrasAndLava() {
        List<Topping> toppings = List.of(
                new Topping(
                        BowlSize.REGULAR,
                        ToppingType.AHI,
                        true
                )
        );

        PokeBowl bowl = new PokeBowl(
                BowlSize.REGULAR,
                Base.BROWN_RICE,
                toppings,
                true
        );

        String description = bowl.getDescription();

        assertTrue(description.contains("Brown Rice"));
        assertTrue(description.contains("Ahi (Tuna) (extra)"));
        assertTrue(description.contains("Make It Lava"));
    }

    @Test
    void pokeBowlIsImmutable() {
        List<Topping> toppings = new ArrayList<>();

        toppings.add(new Topping(
                BowlSize.REGULAR,
                ToppingType.AHI,
                false
        ));

        PokeBowl bowl = new PokeBowl(
                BowlSize.REGULAR,
                Base.WHITE_RICE,
                toppings,
                false
        );

        toppings.clear();

        assertEquals(1, bowl.getToppings().size());
    }

}
