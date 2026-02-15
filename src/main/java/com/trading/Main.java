package com.trading;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Hedge Calculator ===");

        // MNQ/MES
        MnqMesCalculator mnqMes = new MnqMesCalculator();
        mnqMes.printHedgeReport(21500.0, 5800.0, 3);
    }
}