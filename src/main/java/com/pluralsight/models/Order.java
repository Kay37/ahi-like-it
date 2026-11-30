package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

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
