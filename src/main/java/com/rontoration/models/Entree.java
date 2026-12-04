package com.rontoration.models;

public class Entree implements OrderItem {
    private final EntreeCategory category;
    private final String baseStyle;
    private final Size size;
    private final boolean isPodracerThrusterSeared;

    public Entree(EntreeCategory category, String baseStyle, Size size, boolean isPodracerThrusterSeared) {
        if (category == null) {
            throw new IllegalArgumentException("Entree category cannot be null.");
        }

        if (baseStyle == null || baseStyle.isBlank()) {
            throw new IllegalArgumentException("Base style cannot be null or blank.");
        }

        if (!category.getBaseStyles().contains(baseStyle)) {
            throw new IllegalArgumentException("Base style is not valid for this entree category.");
        }

        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        this.category = category;
        this.baseStyle = baseStyle;
        this.size = size;
        this.isPodracerThrusterSeared = isPodracerThrusterSeared;
    }

    public EntreeCategory getCategory() {
        return category;
    }

    public String getBaseStyle() {
        return baseStyle;
    }

    public Size getSize() {
        return size;
    }

    public boolean isPodracerThrusterSeared() {
        return isPodracerThrusterSeared;
    }

    public String getPrepLabel() {
        return this.isPodracerThrusterSeared ? "Podracer-Thruster Seared" : "Standard Prep";
    }

    @Override
    public double getPrice() {
        return category.getBaseStylePrice(this.size);
    }

    @Override
    public String getDescription() {
        return size.getDisplayName() + " " + category.getDisplayName() + " - " + baseStyle + " (" + getPrepLabel() + ")";
    }
}
