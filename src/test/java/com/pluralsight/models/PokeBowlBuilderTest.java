package com.pluralsight.models;

import com.pluralsight.models.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PokeBowlBuilderTest {

    @Test
    void builderRejectsMissingBowlSize() {
        PokeBowlBuilder builder = new PokeBowlBuilder()
                .bowlBase(Base.WHITE_RICE)
                .addTopping(new Topping(
                        BowlSize.REGULAR,
                        ToppingType.AHI,
                        false
                ));

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void builderRejectsMissingBowlBase() {
        PokeBowlBuilder builder = new PokeBowlBuilder()
                .bowlSize(BowlSize.REGULAR)
                .addTopping(new Topping(
                        BowlSize.REGULAR,
                        ToppingType.AHI,
                        false
                ));

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void builderRejectsBowlWithoutToppings() {
        PokeBowlBuilder builder = new PokeBowlBuilder()
                .bowlSize(BowlSize.REGULAR)
                .bowlBase(Base.WHITE_RICE);

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void builderRemovesSelectedTopping() {
        PokeBowlBuilder builder = new PokeBowlBuilder()
                .bowlSize(BowlSize.REGULAR)
                .bowlBase(Base.WHITE_RICE)
                .addTopping(new Topping(
                        BowlSize.REGULAR,
                        ToppingType.AHI,
                        false
                ))
                .addTopping(new Topping(
                        BowlSize.REGULAR,
                        ToppingType.CUCUMBER,
                        false
                ));

        builder.removeTopping(ToppingType.AHI);

        PokeBowl bowl = builder.build();

        assertEquals(1, bowl.getToppings().size());
        assertEquals(
                ToppingType.CUCUMBER,
                bowl.getToppings().get(0).getToppingType()
        );
    }

}
