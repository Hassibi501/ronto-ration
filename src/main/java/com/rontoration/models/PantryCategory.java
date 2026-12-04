package com.rontoration.models;

public enum PantryCategory {
    ROASTER_PROTEINS("Roaster Proteins (Meats)", true, 2.5, 4.5, 6.5, 1.5, 2.5, 3.5),
    RARE_IMPORTS("Rare Galactic Imports & Cheeses", true, 2.0, 3.5, 5.0, 0.8, 1.6, 2.4),
    FIXINGS("Desert & Garden Fixings", false, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
    SAUCES("Galactic Sauces & Glazes", false, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
    ACCOMPANIMENTS("Included Accompaniments", false, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

    private final String displayName;
    private final boolean paid;
    private final double jawaFirstPrice;
    private final double smugglerFirstPrice;
    private final double huttFirstPrice;
    private final double jawaExtraPrice;
    private final double smugglerExtraPrice;
    private final double huttExtraPrice;

    PantryCategory(
            String displayName,
            boolean paid,
            double jawaFirstPrice,
            double smugglerFirstPrice,
            double huttFirstPrice,
            double jawaExtraPrice,
            double smugglerExtraPrice,
            double huttExtraPrice
    ) {
        this.displayName = displayName;
        this.paid = paid;
        this.jawaFirstPrice = jawaFirstPrice;
        this.smugglerFirstPrice = smugglerFirstPrice;
        this.huttFirstPrice = huttFirstPrice;
        this.jawaExtraPrice = jawaExtraPrice;
        this.smugglerExtraPrice = smugglerExtraPrice;
        this.huttExtraPrice = huttExtraPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isPaid() {
        return paid;
    }

    public double getFirstPortionPrice(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        return switch (size) {
            case JAWA -> jawaFirstPrice;
            case SMUGGLER -> smugglerFirstPrice;
            case HUTT -> huttFirstPrice;
        };
    }

    public double getExtraPortionPrice(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        return switch (size) {
            case JAWA -> jawaExtraPrice;
            case SMUGGLER -> smugglerExtraPrice;
            case HUTT -> huttExtraPrice;
        };
    }
}
