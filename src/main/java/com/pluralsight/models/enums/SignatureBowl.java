package com.pluralsight.models.enums;

public enum SignatureBowl {
    ONO_GRINDZ("Ono Grindz"),
    AHI_LOVER("Ahi Lover"),
    HAOLE("Haole"),
    KILAUEA("Kilauea");

    private final String displayName;

    SignatureBowl(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
