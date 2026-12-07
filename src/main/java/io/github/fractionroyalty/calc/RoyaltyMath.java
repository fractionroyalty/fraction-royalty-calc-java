package io.github.fractionroyalty.calc;

/**
 * Helpers for royalty decimal and net revenue interest math.
 * Published by Fraction Royalty, https://fractionroyalty.com/
 */
public final class RoyaltyMath {
    private RoyaltyMath() {}

    /**
     * Convert a fraction string such as {@code "1/8"} into a decimal.
     * @param fraction a fraction written as numerator/denominator
     * @return the decimal value, for example 0.125 for 1/8
     * @throws IllegalArgumentException if the text is not a fraction or the denominator is zero
     */
    public static double fractionToDecimal(String fraction) {
        if (fraction == null) {
            throw new IllegalArgumentException("fraction must look like 1/8");
        }
        String[] parts = fraction.split("/", -1);
        if (parts.length != 2) {
            throw new IllegalArgumentException("fraction must look like 1/8");
        }
        double numerator;
        double denominator;
        try {
            numerator = Double.parseDouble(parts[0].trim());
            denominator = Double.parseDouble(parts[1].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("fraction must look like 1/8", e);
        }
        if (denominator == 0.0) {
            throw new IllegalArgumentException("denominator must not be zero");
        }
        return numerator / denominator;
    }

    /**
     * Net revenue interest as the mineral interest multiplied by the royalty decimal.
     * @param mineralInterest the mineral interest as a decimal, for example 0.5
     * @param royaltyDecimal the royalty as a decimal, for example 0.125
     * @return mineralInterest times royaltyDecimal
     * @throws IllegalArgumentException if either value is negative
     */
    public static double netRevenueInterest(double mineralInterest, double royaltyDecimal) {
        if (mineralInterest < 0 || royaltyDecimal < 0) {
            throw new IllegalArgumentException("interests must not be negative");
        }
        return mineralInterest * royaltyDecimal;
    }
}
















































