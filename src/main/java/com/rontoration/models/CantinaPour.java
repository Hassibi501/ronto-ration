package com.rontoration.models;

public class CantinaPour implements OrderItem {
    private static final double JAWA_PRICE = 3.5;
    private static final double SMUGGLER_PRICE = 5.0;
    private static final double HUTT_PRICE = 6.5;

    private final Size size;
    private final CantinaPourFlavor flavor;

    public CantinaPour(Size size, CantinaPourFlavor flavor) {
        if (size == null) {
            throw new IllegalArgumentException("Drink size cannot be null.");
        }

        if (flavor == null) {
            throw new IllegalArgumentException("Drink flavor cannot be null.");
        }

        this.size = size;
        this.flavor = flavor;
    }

    public Size getSize() {
        return size;
    }

    public CantinaPourFlavor getFlavor() {
        return flavor;
    }

    public static double getPriceForSize(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Drink size cannot be null.");
        }

        return switch (size) {
            case JAWA -> JAWA_PRICE;
            case SMUGGLER -> SMUGGLER_PRICE;
            case HUTT -> HUTT_PRICE;
        };
    }

    @Override
    public double getPrice() {
        return getPriceForSize(size);
    }

    @Override
    public String getDescription() {
        return flavor.getMenuLabel() + " - " + size.getDisplayName();
    }
}
