package com.pluralsight.models;

import java.math.BigDecimal;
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
        //TODO: once MenuItem() has getPrice();
        // for (MenuItem item : items) {total = total.add(item.getPrice()); }
        return total;
    }

    public void confirm() {
        confirmed = true;
    }

}
