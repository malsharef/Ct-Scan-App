package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.BufferedWriter;

class HeaderFormatterTest {

    @Test
    void testReadHeader() {
        PatientData result = HeaderFormatter.readHeader(new BufferedReader(null, 0), new PatientData());
        Assertions.assertEquals(new PatientData(), result);
    }

    @Test
    void testWriteHeader() {
        HeaderFormatter.writeHeader(new BufferedWriter(null, 0), new PatientData());
    }
}
