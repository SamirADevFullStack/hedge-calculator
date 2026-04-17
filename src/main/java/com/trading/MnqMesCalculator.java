package com.trading;

/**
 * Computes the dollar-neutral hedge between MNQ (Micro Nasdaq) and
 * MES (Micro S&amp;P 500) futures.
 *
 * <p>This class is intentionally free of any I/O or formatting concerns.
 * It returns plain values / {@link HedgeResult} instances so callers can
 * decide how to render them. Use {@link HedgeReportFormatter} to turn a
 * {@link HedgeResult} into a printable string.
 */
public class MnqMesCalculator {

    public static final String MNQ_SYMBOL = "MNQ";
    public static final String MES_SYMBOL = "MES";

    // MNQ : Micro Nasdaq → multiplicateur $2
    public static final int MNQ_MULTIPLIER = 2;

    // MES : Micro S&P 500 → multiplicateur $5
    public static final int MES_MULTIPLIER = 5;

    private final HedgeCalculator hedgeCalculator;

    public MnqMesCalculator() {
        this(new HedgeCalculator());
    }

    /** Exposed for tests that want to inject a stub/spy hedge calculator. */
    public MnqMesCalculator(HedgeCalculator hedgeCalculator) {
        this.hedgeCalculator = hedgeCalculator;
    }

    /**
     * Number of MES contracts required to hedge {@code mnqContracts} MNQ contracts.
     */
    public double calculateMesContracts(double mnqPrice, double mesPrice, int mnqContracts) {
        double ratio = hedgeCalculator.calculateHedgeRatio(
                mnqPrice, MNQ_MULTIPLIER,
                mesPrice, MES_MULTIPLIER
        );
        return ratio * mnqContracts;
    }

    /**
     * Build a {@link HedgeResult} describing the full MNQ/MES hedge. The
     * returned value carries every piece of data the old {@code printHedgeReport}
     * used to format, but leaves rendering to the caller.
     */
    public HedgeResult computeHedge(double mnqPrice, double mesPrice, int mnqContracts) {
        double mesContracts = calculateMesContracts(mnqPrice, mesPrice, mnqContracts);
        return new HedgeResult(
                MNQ_SYMBOL, mnqPrice, MNQ_MULTIPLIER, mnqContracts,
                MES_SYMBOL, mesPrice, MES_MULTIPLIER, mesContracts
        );
    }
}
