package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HeaderFormatterTest {

    @Test
    void testWriteAndReadHeader() throws IOException {
        PatientData testPatient = new PatientData();
        testPatient.setName("Max Mustermann");
        testPatient.setBirthdate("14.07.1999");
        testPatient.setHeight(180);
        testPatient.setWeight(80);
        testPatient.setId("123123123");
        testPatient.setDimensions(12, 10, 50);


        File tempFile = File.createTempFile("headerTest", ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            HeaderFormatter.writeHeader(writer, testPatient);
        }


        PatientData readBack;
        try (BufferedReader reader = new BufferedReader(new FileReader(tempFile))) {
            readBack = HeaderFormatter.readHeader(reader, testPatient);
        }

        assertEquals(testPatient, readBack);
    }

}
