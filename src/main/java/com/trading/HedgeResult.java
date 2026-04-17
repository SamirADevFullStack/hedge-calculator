package com.trading;

/**
 * Immutable value object describing the outcome of a hedge calculation
 * between two futures contracts (a "base" leg and a "hedge" leg).
 *
 * <p>This type carries only data; it does not know how to be displayed.
 * Rendering is the responsibility of {@link HedgeReportFormatter}.
 */
public final class HedgeResult {

    private final String baseSymbol;
    private final double basePrice;
    private final int baseMultiplier;
    private final int baseContracts;

    private final String hedgeSymbol;
    private final double hedgePrice;
    private final int hedgeMultiplier;
    private final double hedgeContracts;

    public HedgeResult(
            String baseSymbol, double basePrice, int baseMultiplier, int baseContracts,
            String hedgeSymbol, double hedgePrice, int hedgeMultiplier, double hedgeContracts) {
        this.baseSymbol = baseSymbol;
        this.basePrice = basePrice;
        this.baseMultiplier = baseMultiplier;
        this.baseContracts = baseContracts;
        this.hedgeSymbol = hedgeSymbol;
        this.hedgePrice = hedgePrice;
        this.hedgeMultiplier = hedgeMultiplier;
        this.hedgeContracts = hedgeContracts;
    }

    public String getBaseSymbol() {
        return baseSymbol;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getBaseMultiplier() {
        return baseMultiplier;
    }

    public int getBaseContracts() {
        return baseContracts;
    }

    public String getHedgeSymbol() {
        return hedgeSymbol;
    }

    public double getHedgePrice() {
        return hedgePrice;
    }

    public int getHedgeMultiplier() {
        return hedgeMultiplier;
    }

    public double getHedgeContracts() {
        return hedgeContracts;
    }

    /** Dollar value of a single base contract (price * multiplier). */
    public double getBaseNotional() {
        return basePrice * baseMultiplier;
    }

    /** Dollar value of a single hedge contract (price * multiplier). */
    public double getHedgeNotional() {
        return hedgePrice * hedgeMultiplier;
    }
}
