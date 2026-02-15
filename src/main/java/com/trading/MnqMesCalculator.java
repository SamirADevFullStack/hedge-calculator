package com.trading;

public class MnqMesCalculator {

    // MNQ : Micro Nasdaq → multiplicateur $2
    private static final int MNQ_MULTIPLIER = 2;

    // MES : Micro S&P 500 → multiplicateur $5
    private static final int MES_MULTIPLIER = 5;

    private final HedgeCalculator hedgeCalculator;

    public MnqMesCalculator() {
        this.hedgeCalculator = new HedgeCalculator();
    }

    /**
     * Calcule combien de contrats MES pour hedger N contrats MNQ
     */
    public double calculateMesContracts(double mnqPrice, double mesPrice, int mnqContracts) {
        double ratio = hedgeCalculator.calculateHedgeRatio(
                mnqPrice, MNQ_MULTIPLIER,
                mesPrice, MES_MULTIPLIER
        );
        return ratio * mnqContracts;
    }

    public void printHedgeReport(double mnqPrice, double mesPrice, int mnqContracts) {
        double mesContracts = calculateMesContracts(mnqPrice, mesPrice, mnqContracts);

        System.out.println("\n=== MNQ/MES Hedge Report ===");
        System.out.printf("MNQ Price    : $%.2f (x%d = $%.0f/contrat)%n",
                mnqPrice, MNQ_MULTIPLIER, mnqPrice * MNQ_MULTIPLIER);
        System.out.printf("MES Price    : $%.2f (x%d = $%.0f/contrat)%n",
                mesPrice, MES_MULTIPLIER, mesPrice * MES_MULTIPLIER);
        System.out.printf("Position     : %d contrats MNQ%n", mnqContracts);
        System.out.printf("Hedge requis : %.1f contrats MES%n", mesContracts);
    }
}