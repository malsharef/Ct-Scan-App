import de.hsheilbronn.mib.group16.swing.ui.model.DateUtil;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Class that tests the methods of DateUtil
 */
class DateUtilTest {

    /**
     * Tests parsing Date from a file
     */
    @Test
    void parseFromStorage_shouldParseGermanFormat() {
        LocalDate date = DateUtil.parseFromStorage("01.12.2023");
        assertEquals(LocalDate.of(2023, 12, 1), date);
    }

    /**
     * Tests formatting a date for a file
     */
    @Test
    void formatForStorage_shouldUseGermanFormat() {
        String text = DateUtil.formatForStorage(LocalDate.of(2023, 12, 1));
        assertEquals("01.12.2023", text);
    }

    /**
     * Tests formatting a german Date for the app
     */
    @Test
    void formatForLocale_germany() {
        LocalDate date = LocalDate.of(2024, 1, 31);
        String text = DateUtil.formatForLocale(date, Locale.GERMANY);
        assertEquals("31.01.2024", text);
    }

    /**
     * Tests formatting an english Date for the app
     */
    @Test
    void formatForLocale_english() {
        LocalDate date = LocalDate.of(2024, 1, 31);
        String text = DateUtil.formatForLocale(date, Locale.ENGLISH);
        assertEquals("01/31/2024", text);
    }

    /**
     * Tests parsing a german date from the app
     */
    @Test
    void parseFromLocale_germany() {
        LocalDate date = DateUtil.parseFromLocale("31.01.2024", Locale.GERMANY);
        assertEquals(LocalDate.of(2024, 1, 31), date);
    }

    /**
     * Tests parsing an english date from the app
     */
    @Test
    void parseFromLocale_english() {
        LocalDate date = DateUtil.parseFromLocale("01/31/2024", Locale.ENGLISH);
        assertEquals(LocalDate.of(2024, 1, 31), date);
    }
}
