package com.trading;

public class MgcSilCalculator {

    private static final int MGC_MULTIPLIER = 10;
    private static final int SIL_MULTIPLIER = 1000;

    private final HedgeCalculator hedgeCalculator;

    public MgcSilCalculator() {
        this.hedgeCalculator = new HedgeCalculator();
    }

    public double calculateSilContracts(double mgcPrice, double silPrice, int mgcContracts) {
        double ratio = hedgeCalculator.calculateHedgeRatio(
                mgcPrice, MGC_MULTIPLIER,
                silPrice, SIL_MULTIPLIER
        );
        return ratio * mgcContracts;
    }

    public void printHedgeReport(double mgcPrice, double silPrice, int mgcContracts) {
        double silContracts = calculateSilContracts(mgcPrice, silPrice, mgcContracts);

        System.out.println("\n=== MGC/SIL Hedge Report ===");
        System.out.printf("MGC Price    : $%.2f (x%d = $%.0f/contrat)%n",
                mgcPrice, MGC_MULTIPLIER, mgcPrice * MGC_MULTIPLIER);
        System.out.printf("SIL Price    : $%.2f (x%d = $%.0f/contrat)%n",
                silPrice, SIL_MULTIPLIER, silPrice * SIL_MULTIPLIER);
        System.out.printf("Position     : %d contrats MGC%n", mgcContracts);
        System.out.printf("Hedge requis : %.4f contrats SIL%n", silContracts);
    }
}