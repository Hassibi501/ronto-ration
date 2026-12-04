package com.rontoration.models;

import java.util.List;

public enum EntreeCategory {
    STREET_WRAPS(
            "Street Wraps & Handhelds",
            List.of("Batuuan Pita Wrap", "Polystarch Portion Flatbread",
                    "Crispy Kajaka Shell", "Corellian Spiced Bun"),
            8.5, 14.0, 19.5
    ),
    ROASTER_PLATTERS(
            "Roaster Platters & Grills",
            List.of("Roasted Topato & Chokeroot Mash", "Batuuan Herbed Grain",
                    "Charred Hearth Flatbread", "Seared Hubba Gourd Bed"),
            12.5, 19.0, 26.0
    ),
    GALACTIC_BOWLS(
            "Galactic Bowls & Hearth Stews",
            List.of("Surabat Spiced Noodle Broth", "Felucian Herb Grain Bowl",
                    "Dagobah Rootleaf Broth", "Naboo Golden Lichen Rice"),
            11.5, 18.0, 24.5
    );

    private final String displayName;
    private final List<String> baseStyles;
    private final double jawaPrice;
    private final double smugglerPrice;
    private final double huttPrice;

    EntreeCategory(String displayName, List<String> baseStyles, double jawaPrice, double smugglerPrice, double huttPrice) {
        this.displayName = displayName;
        this.baseStyles = baseStyles;
        this.jawaPrice = jawaPrice;
        this.smugglerPrice = smugglerPrice;
        this.huttPrice = huttPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<String> getBaseStyles() {
        return baseStyles;
    }

    public String getBaseStyle(int menuChoice) {
        if (menuChoice < 1 || menuChoice > baseStyles.size()) {
            throw new IllegalArgumentException("Invalid base style option: " + menuChoice);
        }

        // converts 1-based menu number to 0-based list index
        return baseStyles.get(menuChoice - 1);
    }

    public double getBaseStylePrice(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        return switch (size) {
            case JAWA -> jawaPrice;
            case SMUGGLER -> smugglerPrice;
            case HUTT -> huttPrice;
        };
    }

    public static EntreeCategory fromMenuChoice(int menuChoice) {
        return switch (menuChoice) {
            case 1 -> STREET_WRAPS;
            case 2 -> ROASTER_PLATTERS;
            case 3 -> GALACTIC_BOWLS;
            default -> throw new IllegalArgumentException("Invalid entree category option: " + menuChoice);
        };
    }
}

