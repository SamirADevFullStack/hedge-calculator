package com.trading;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Hedge Calculator ===");

        // MGC/SIL
        MgcSilCalculator mgcSil = new MgcSilCalculator();
        mgcSil.printHedgeReport(2650.0, 31.5, 5);
    }
}