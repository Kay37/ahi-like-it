package com.pluralsight.models.enums;

public enum Base {
    WHITE_RICE("White Rice"),
    BROWN_RICE("Brown Rice"),
    MIXED_GREENS("Mixed Greens"),
    HALF_AND_HALF("Half Rice, Half Greens");

    private final String displayName;

    Base(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
