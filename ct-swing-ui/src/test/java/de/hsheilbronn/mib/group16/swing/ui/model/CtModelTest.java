package de.hsheilbronn.mib.group16.swing.ui.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing CTModel class.
 */
class CtModelTest {

    private CtModel model;

    @BeforeEach
    void setup() {
        model = new CtModel(null);
    }


    /**
     * Test create slice throws exception without patient.
     */
    @Test
    void testCreateSliceThrowsExceptionWithoutPatient() {
        assertThrows(Exception.class, () -> {
            model.createSlice("Frontal", 0);
        });
    }

    /**
     * Tests removing file ending ct.
     *
     * @throws Exception the exception
     */
    @Test
    void testRemoveFileEndingCt() throws Exception {
        Method m = CtModel.class.getDeclaredMethod("removeFileEnding", File.class);
        m.setAccessible(true);

        String result = (String) m.invoke(model, new File("test.ct"));
        assertTrue(result.endsWith("test"));
    }

    /**
     * Tests removing file ending txt.
     *
     * @throws Exception the exception
     */
    @Test
    void testRemoveFileEndingTxt() throws Exception {
        Method m = CtModel.class.getDeclaredMethod("removeFileEnding", File.class);
        m.setAccessible(true);

        String result = (String) m.invoke(model, new File("data.txt"));
        assertTrue(result.endsWith("data"));
    }

    /**
     * Tests switching the locale.
     */
    @Test
    void testSwitchLocale() {
        assertDoesNotThrow(() -> {
            model.setLocale(Locale.GERMANY);
            model.setLocale(Locale.US);
        });
    }

    /**
     * Tests save file throws exception.
     */
    @Test
    void testSaveFileThrowsException() {
        assertThrows(Exception.class, () -> {
            model.saveFile();
        });
    }

    /**
     * Tests save as file throws exception.
     */
    @Test
    void testSaveAsFileThrowsException() {
        assertThrows(Exception.class, () -> {
            model.saveAsFile();
        });
    }

}
