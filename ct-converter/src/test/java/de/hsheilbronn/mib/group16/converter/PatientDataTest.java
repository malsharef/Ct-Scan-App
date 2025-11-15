package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PatientDataTest {
    //Field values of type short[] - was not mocked since Mockito doesn't mock arrays
    PatientData patientData = new PatientData();

    @Test
    void testSetWeight() {
        patientData.setWeight(0);
    }

    @Test
    void testSetHeight() {
        patientData.setHeight(0);
    }

    @Test
    void testSetDimensions() {
        patientData.setDimensions(0, 0, 0);
    }

    @Test
    void testGetValues() {
        short[] result = patientData.getValues();
        Assertions.assertArrayEquals(new short[][][]{new short[][]{new short[]{(short) 0}}}, result);
    }

    @Test
    void testToString() {
        String result = patientData.toString();
        Assertions.assertEquals("replaceMeWithExpectedResult", result);
    }
}

