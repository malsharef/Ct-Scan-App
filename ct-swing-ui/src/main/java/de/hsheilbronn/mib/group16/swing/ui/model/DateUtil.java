package de.hsheilbronn.mib.group16.swing.ui.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class DateUtil {
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(Locale.GERMANY);

    private DateUtil() {}

    public static LocalDate parseFromStorage(String text) {
        return LocalDate.parse(text, formatter);
    }

    public static String formatForStorage(LocalDate date) {
        return date.format(formatter);
    }

    public static String formatForLocale(LocalDate date, Locale locale) {
        DateTimeFormatter localFormatter;

        if (Locale.GERMANY.getLanguage().equals(locale.getLanguage())) {
            localFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(locale);
        } else {
            localFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy").withLocale(locale);
        }

        return date.format(localFormatter);
    }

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
