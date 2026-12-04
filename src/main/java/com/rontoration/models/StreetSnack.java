package com.rontoration.models;

public class StreetSnack implements OrderItem {
    public static final double FLAT_PRICE = 4.5;

    private final StreetSnackType snackType;

    public StreetSnack(StreetSnackType snackType) {
        if (snackType == null) {
            throw new IllegalArgumentException("Street snack type cannot be null.");
        }

        this.snackType = snackType;
    }

    public StreetSnackType getSnackType() {
        return snackType;
    }

    @Override
    public double getPrice() {
        return FLAT_PRICE;
    }

    @Override
    public String getDescription() {
        return snackType.getMenuLabel();
    }
}
