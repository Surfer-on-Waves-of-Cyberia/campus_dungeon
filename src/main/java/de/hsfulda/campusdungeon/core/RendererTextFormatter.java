package de.hsfulda.campusdungeon.core;

final class RendererTextFormatter {

    private static final String HEADER_PREFIX = "=== ";
    private static final String HEADER_SUFFIX = " ===";

    private static final String WEEK_PREFIX = "Week: ";
    private static final String STRESS_PREFIX = "Stress: ";
    private static final String LOCATION_PREFIX = "Location: ";

    private static final String PERCENTAGE_PREFIX = " (";
    private static final String PERCENTAGE_SUFFIX = "%)";
    private static final int PROGRESS_BAR_LENGTH = 10;
    private static final String FILLED_PROGRESS_CHARACTER = "#";
    private static final String EMPTY_PROGRESS_CHARACTER = "-";
    private static final String KEY_VALUE_SEPARATOR = ": ";

    private RendererTextFormatter() {
    }

    static String formatHeader(String text) {
        return HEADER_PREFIX + text + HEADER_SUFFIX;
    }

    static String formatPrefixedText(
            String prefix,
            String text) {
        return prefix + text;
    }

    static String formatWeek(int week) {
        return WEEK_PREFIX + week;
    }

    static String formatStress(int stressLevel) {
        return STRESS_PREFIX + stressLevel;
    }

    static String formatLocation(String location) {
        return LOCATION_PREFIX + location;
    }

    static String formatProgress(
            String label,
            int current,
            int maximum) {
        return label + ": " + current + "/" + maximum;
    }

    static String formatNumberedEntry(int index, String text) {
    return index + ") " + text;
    }

    static String formatProgressPercentage(
            String label,
            int current,
            int maximum) {

        int percentage = calculatePercentage(current, maximum);

    return formatProgress(
            label,
            current,
            maximum)
            + PERCENTAGE_PREFIX
            + percentage
            + PERCENTAGE_SUFFIX;
    
    }

    private static int calculatePercentage(
            int current,
            int maximum) {
        return current * 100 / maximum;
    }

    static String formatProgressBar(
            String label,
            int current,
            int maximum) {

        int filled = current * PROGRESS_BAR_LENGTH / maximum;

        String bar =
                FILLED_PROGRESS_CHARACTER.repeat(filled)
                + EMPTY_PROGRESS_CHARACTER.repeat(
                        PROGRESS_BAR_LENGTH - filled);

        return label + ": [" + bar + "]";
    }

    static String formatKeyValue(String key, String value) {
        return key + KEY_VALUE_SEPARATOR + value;
    }
}