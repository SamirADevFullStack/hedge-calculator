package com.trading;

public class HedgeCalculator {

    /**
     * Calcule le hedge ratio entre deux contrats futures
     * pour obtenir une position dollar-neutre
     *
     * @param priceA     Prix du contrat A
     * @param multiplierA Multiplicateur du contrat A
     * @param priceB     Prix du contrat B
     * @param multiplierB Multiplicateur du contrat B
     * @return Nombre de contrats B nécessaires pour hedger 1 contrat A
     */
    public double calculateHedgeRatio(
            double priceA, int multiplierA,
            double priceB, int multiplierB) {

        double dollarValueA = priceA * multiplierA;
        double dollarValueB = priceB * multiplierB;
        return dollarValueA / dollarValueB;
    }
}