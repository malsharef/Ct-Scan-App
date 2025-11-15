package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class DefaultConverterTest {
    DefaultConverter defaultConverter = DefaultConverter.getInstance();


    @Test
    void testInputWithTxtEnding() {

        assertThrows(IllegalArgumentException.class, () -> {
            defaultConverter.convert("Musterstadt 1", "dataViewer2.txt");

        });

    }


}
