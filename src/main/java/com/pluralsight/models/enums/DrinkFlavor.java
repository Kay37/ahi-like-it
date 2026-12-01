package com.pluralsight.models.enums;

public enum DrinkFlavor {
    GUAVA("Guava"),
    LILIKOI("Lilikoi"),
    ICED_TEA("Iced Tea"),
    GREEN_TEA("Green Tea"),
    PINEAPPLE("Pineapple"),
    ORANGE("Orange"),
    MANGO("Mango"),
    FRUIT_PUNCH("Fruit Punch");

    private final String displayName;

    DrinkFlavor(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
