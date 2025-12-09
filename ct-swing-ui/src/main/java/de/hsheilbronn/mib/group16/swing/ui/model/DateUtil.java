package de.hsheilbronn.mib.group16.swing.ui.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

/**
 * Utility class for handling date parsing and formatting based on locale.
 */
public class DateUtil {
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(Locale.GERMANY);

    private DateUtil() {}

    /**
     * Parse from storage local date.
     *
     * @param text the t
     * @return the local date
     */
    public static LocalDate parseFromStorage(String text) {
        return LocalDate.parse(text, formatter);
    }

    /**
     * Format for storage string.
     *
     * @param date the date of the wanted language
     * @return the string
     */
    public static String formatForStorage(LocalDate date) {
        return date.format(formatter);
    }

    /**
     * chooses the correct date format for the given locale
     *
     * @param date   the date of the wanted language
     * @param locale the locale
     * @return the string
     */
    public static String formatForLocale(LocalDate date, Locale locale) {
        DateTimeFormatter localFormatter;

        if (Locale.GERMANY.getLanguage().equals(locale.getLanguage())) {
            localFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(locale);
        } else {
            localFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy").withLocale(locale);
        }

        return date.format(localFormatter);
    }

    /**
     *
     * Chooses the correct date format for the given locale and parses the text accordingly
     *
     * @param text   the text
     * @param locale the locale
     * @return the local date
     */
    public static LocalDate parseFromLocale(String text, Locale locale) {
        DateTimeFormatter localFormatter;

        if (Locale.GERMANY.getLanguage().equals(locale.getLanguage())) {
            localFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(locale);
        } else {
            localFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy").withLocale(locale);
        }

        return LocalDate.parse(text, localFormatter);
    }
}
