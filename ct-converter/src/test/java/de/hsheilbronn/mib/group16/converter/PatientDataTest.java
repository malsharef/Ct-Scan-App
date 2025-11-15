package de.hsheilbronn.mib.group16.converter;

import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class PatientDataTest {

    PatientData patientData = new PatientData();

    @Test
    void testSetWeightLarge() {

        assertThrows(IllegalArgumentException.class, () -> {

            patientData.setWeight(1500);
        });

    }

    @Test
    void testSetWeightZero() {

        assertThrows(IllegalArgumentException.class, () -> {

            patientData.setWeight(0);
        });

    }


    @Test
    void testSetHeightZero() {

        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setHeight(0);
        });
    }

    @Test
    void testSetHeightLarge() {

        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setHeight(800);
        });
    }

    @Test
    void testSetDimensionsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setDimensions(0, 0, 0);
        });
    }
}

