package com.pluralsight.models;

import com.pluralsight.models.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderIsEmptyAndInvalid() {
        Order order = new Order();

        assertFalse(order.isValid());
        assertEquals(
                BigDecimal.ZERO,
                order.calculateTotal()
        );
    }

    @Test
    void orderCalculatesMixedItemTotal() {
        Order order = new Order();

        PokeBowl bowl = new PokeBowl(
                BowlSize.KEIKI,
                Base.WHITE_RICE,
                List.of(new Topping(
                        BowlSize.KEIKI,
                        ToppingType.CUCUMBER,
                        false
                )),
                false
        );

        Drink drink = new Drink(
                DrinkSize.MEDIUM,
                DrinkType.HAWAIIAN_MOON,
                DrinkFlavor.LILIKOI
        );

        SpamMusubi musubi = new SpamMusubi(
                MusubiType.CLASSIC
        );

        order.addItem(bowl);
        order.addItem(drink);
        order.addItem(musubi);

        assertTrue(order.isValid());

        assertEquals(
                new BigDecimal("17.50"),
                order.calculateTotal()
        );
    }
}
