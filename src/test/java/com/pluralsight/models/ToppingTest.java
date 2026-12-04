package com.pluralsight.models;

import com.pluralsight.models.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ToppingTest {

    @Test
    void proteinToppingHasCorrectPrice() {
        Topping topping = new Topping(
                BowlSize.BIG_MAKUAHINE,
                ToppingType.AHI,
                false
        );

        assertEquals(
                new BigDecimal("3.00"),
                topping.getPrice()
        );
    }

    @Test
    void extraProteinHasCorrectPrice() {
        Topping topping = new Topping(
                BowlSize.BIG_MAKUAHINE,
                ToppingType.AHI,
                true
        );

        assertEquals(
                new BigDecimal("4.50"),
                topping.getPrice()
        );
    }

    @Test
    void extraPremiumToppingHasCorrectPrice() {
        Topping topping = new Topping(
                BowlSize.BIG_MAKUAHINE,
                ToppingType.AVOCADO,
                true
        );

        assertEquals(
                new BigDecimal("3.15"),
                topping.getPrice()
        );
    }

    @Test
    void regularToppingIsFree() {
        Topping topping = new Topping(
                BowlSize.REGULAR,
                ToppingType.CUCUMBER,
                true
        );

        assertEquals(
                new BigDecimal("0.00"),
                topping.getPrice()
        );
    }


}
