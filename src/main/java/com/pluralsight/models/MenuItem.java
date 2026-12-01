package com.pluralsight.models;

import java.math.BigDecimal;

//! Parent class of all children (items) that are on this store's menu.
//! Every child of MenuItem will have a name and have a getPrice() method
public abstract class MenuItem implements Priceable {

    private final String name;

    public MenuItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
