package de.hsheilbronn.mib.group16.swing.ui.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class CtModelTest {

    private CtModel model;

    @BeforeEach
    void setup() {
        model = new CtModel(null);
    }


    @Test
    void testCreateSliceThrowsExceptionWithoutPatient() {
        assertThrows(Exception.class, () -> {
            model.createSlice("Frontal", 0);
        });
    }

    @Test
    void testRemoveFileEndingCt() throws Exception {
        Method m = CtModel.class.getDeclaredMethod("removeFileEnding", File.class);
        m.setAccessible(true);

        String result = (String) m.invoke(model, new File("test.ct"));
        assertTrue(result.endsWith("test"));
    }

    @Test
    void testRemoveFileEndingTxt() throws Exception {
        Method m = CtModel.class.getDeclaredMethod("removeFileEnding", File.class);
        m.setAccessible(true);

        String result = (String) m.invoke(model, new File("data.txt"));
        assertTrue(result.endsWith("data"));
    }

    @Test
    void testSwitchLocale() {
        assertDoesNotThrow(() -> {
            model.setLocale(Locale.GERMANY);
            model.setLocale(Locale.US);
        });
    }

    @Test
    void testSaveFileThrowsException() {
        assertThrows(Exception.class, () -> {
            model.saveFile();
        });
    }

    @Test
    void testSaveAsFileThrowsException() {
        assertThrows(Exception.class, () -> {
            model.saveAsFile();
        });
    }

}
