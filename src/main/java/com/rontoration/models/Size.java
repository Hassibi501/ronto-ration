package com.rontoration.models;

import java.util.Locale;

public enum Size {

    JAWA("Jawa (S)"),
    SMUGGLER("Smuggler / \"Smug\" (M)"),
    HUTT("Hutt (L)");

    private final String displayName;

    Size(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Size fromInput(String rawInput) {
        if (rawInput == null || rawInput.isBlank()) {
            throw new IllegalArgumentException("Size input cannot be empty.");
        }

        String normalizedSizeInput = rawInput.trim().toLowerCase(Locale.ROOT);

        return switch (normalizedSizeInput) {
            case "1", "jawa" -> Size.JAWA;
            case "2", "smuggler", "smug" -> Size.SMUGGLER;
            case "3", "hutt" -> Size.HUTT;
            default -> throw new IllegalArgumentException("Unrecognized size: " + rawInput);
        };

    }

}

