package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link PatientData}
 */
class PatientDataTest {

    /**
     * Instance of {@link PatientData}
     */
    PatientData patientData = new PatientData();

    /**
     * Tests whether Exception is thrown for weight above maximum limit
     */
    @Test
    void testSetWeightLarge() {

        assertThrows(IllegalArgumentException.class, () -> {

            patientData.setWeight(1500);
        });

    }

    /**
     * Tests whether Exception is thrown for weight under minimum limit
     */
    @Test
    void testSetWeightZero() {

        assertThrows(IllegalArgumentException.class, () -> {

            patientData.setWeight(0);
        });

    }


    /**
     * Tests whether Exception is thrown for height under minimum limit
     */
    @Test
    void testSetHeightZero() {

        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setHeight(0);
        });
    }

    /**
     * Tests whether Exception is thrown for height above maximum limit
     */
    @Test
    void testSetHeightLarge() {

        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setHeight(800);
        });
    }

    /**
     * Tests whether Exception is thrown for dimensions being zero
     */
    @Test
    void testSetDimensionsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            patientData.setDimensions(0, 0, 0);
        });
    }
}

