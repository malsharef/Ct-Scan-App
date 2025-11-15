package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for {@link DefaultConverter}
 */
class DefaultConverterTest {
    /**
     * Instance of {@link DefaultConverter}
     */
    DefaultConverter defaultConverter = DefaultConverter.getInstance();


    /**
     * Tests whether class throws IllegalArgumentException for input file WITH file ending
     */
    @Test
    void testInputWithTxtEnding() {

        assertThrows(IllegalArgumentException.class, () -> {
            defaultConverter.convert("Musterstadt 1", "dataViewer2.txt");

        });

    }


}
