package com.pluralsight.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {

    //! I transitioned from two lists to one list that holds all kinds of items with a price.
    //! Much easier to manage this way - MenuItem is abstract and holds different kinds of items instead of
    //! lots of repeated code by not using Abstract / parent & child concepts.
    private List<MenuItem> items;

    private boolean confirmed;

    public Order() {
        items = new ArrayList<>();
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;

    }

    //! Method to calculate the total of the order. Once each item on the menu has a functioning method to getPrice
    //! it will loop over every item in the list and add up their prices.
    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : items) {
            //? We have to do total = total.add and not just total.add because a BigDecimal is immutable. .add can't
            //? change the original BigDecimal total as it's "the final product", so we have to build a NEW BigDecimal
            //? with the sum and return it, and total = ... tells total to point at that new BigDecimal.
            //? If we just do total.add without total = , it will compile but the BigDecimal that we just built will be
            //? thrown away and not saved in memory.
            total = total.add(item.getPrice());
        }
        return total;
    }

    public void confirm() {
        confirmed = true;
    }

    public boolean isValid() {
        return !items.isEmpty();
    }

    @Override
    public String toString() {
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy - hh:mm:ss a");
        String formattedDate = localDateTime.format(formatter);

        String header = "Ahi Like It - Hawaiian Poke Bowls\n" + formattedDate + "\nItems: \n----------------------\n";

        String orderItems = "";
        int itemCount = 1;
        for (MenuItem item : items) {
            orderItems += itemCount + ") $" + item.getPrice() + " " + item.getDescription() + "\n";
            itemCount++;
        }

        String footer = "----------------------\nTotal: $" +  calculateTotal();

        return header + orderItems + footer;
    }

}
