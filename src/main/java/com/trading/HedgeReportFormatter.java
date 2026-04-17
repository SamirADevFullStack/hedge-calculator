package com.trading;

import java.util.Locale;

/**
 * Formats a {@link HedgeResult} into a human-readable report string.
 *
 * <p>Kept separate from the calculators so that:
 * <ul>
 *   <li>Calculation logic can be unit-tested without parsing stdout.</li>
 *   <li>The same result can be rendered to different sinks (console, logs, UI).</li>
 * </ul>
 */
public class HedgeReportFormatter {

    private static final String DEFAULT_TITLE_FORMAT = "%s/%s Hedge Report";

    /** Decimal places used for the hedge contract count. Defaults to 1. */
    private final int hedgeContractsPrecision;

    public HedgeReportFormatter() {
        this(1);
    }

    public HedgeReportFormatter(int hedgeContractsPrecision) {
        if (hedgeContractsPrecision < 0) {
            throw new IllegalArgumentException(
                    "hedgeContractsPrecision must be non-negative, got " + hedgeContractsPrecision);
        }
        this.hedgeContractsPrecision = hedgeContractsPrecision;
    }

    /**
     * Render {@code result} as a multi-line report. The output is identical in
     * shape to what the calculators used to print directly, but returning a
     * {@link String} makes the formatting easy to assert in tests.
     */
    public String format(HedgeResult result) {
        String title = String.format(
                DEFAULT_TITLE_FORMAT, result.getBaseSymbol(), result.getHedgeSymbol());

        StringBuilder sb = new StringBuilder();
        sb.append('\n').append("=== ").append(title).append(" ===").append('\n');
        sb.append(String.format(
                Locale.ROOT,
                "%s Price    : $%.2f (x%d = $%.0f/contrat)%n",
                result.getBaseSymbol(),
                result.getBasePrice(),
                result.getBaseMultiplier(),
                result.getBaseNotional()));
        sb.append(String.format(
                Locale.ROOT,
                "%s Price    : $%.2f (x%d = $%.0f/contrat)%n",
                result.getHedgeSymbol(),
                result.getHedgePrice(),
                result.getHedgeMultiplier(),
                result.getHedgeNotional()));
        sb.append(String.format(
                Locale.ROOT,
                "Position     : %d contrats %s%n",
                result.getBaseContracts(),
                result.getBaseSymbol()));
        sb.append(String.format(
                Locale.ROOT,
                "Hedge requis : %." + hedgeContractsPrecision + "f contrats %s%n",
                result.getHedgeContracts(),
                result.getHedgeSymbol()));
        return sb.toString();
    }
}
