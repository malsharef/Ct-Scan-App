package de.hsheilbronn.mib.group16.swing.ui.model;

import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.converter.*;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferUShort;
import java.io.File;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

/**
 * The {@code CtModel} class represents the data and business logic layer
 * of the CT application. It manages patient data, file I/O operations,
 * and image slice generation
 */
public class CtModel {
    private final CtUI ctUI;
    private int fileOpened = 0;
    private String currentFileName;
    private String currentFilePath;
    private PatientData editedPatient;
    private PatientData currentPatient;
    private final ResourceBundle labels;
    private Locale currentLocale;

    /**
     * Instantiates a new Ct model.
     *
     * @param ui the ui
     */
    public CtModel(CtUI ui) {
        this.ctUI = ui;
        labels = ResourceBundle.getBundle("MessageBundle", Locale.getDefault());
        this.currentLocale = Locale.getDefault();
    }


    public void setLocale(Locale locale) {
        this.currentLocale = locale;
        if (currentPatient != null) {
            updateFields();
        }
    }

    /**
     * Opens a file chooser dialog to load patient data files for the CT application.
     * The method supports ct or bin/txt as input formats
     * <p>
     * After reading the files the data fields are updated with the corresponding data and the
     * image is loaded in.
     *
     * @throws IllegalArgumentException if the user selects an invalid combination of files. The error gets logged.
     */
    public void loadFile() throws Exception {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
        chooser.setMultiSelectionEnabled(true);
        FileNameExtensionFilter ctFilter = new FileNameExtensionFilter("Musterstadt 1 (*.ct)", "ct");
        FileNameExtensionFilter binTxtFilter = new FileNameExtensionFilter("Musterstadt 2 (*.txt, *.bin)", "txt", "bin");
        chooser.addChoosableFileFilter(ctFilter);
        chooser.addChoosableFileFilter(binTxtFilter);

        int result = chooser.showOpenDialog(ctUI.getFrame());
        File[] selectedFiles = chooser.getSelectedFiles();
        if (result == JFileChooser.APPROVE_OPTION) {

            currentFilePath = chooser.getSelectedFile().getAbsolutePath();
            currentFileName = chooser.getSelectedFile().getName();

            if (selectedFiles.length == 1 && currentFileName.endsWith(".ct")) {
                Musterstadt2Reader m2Reader = Musterstadt2Reader.getInstance();
                String fileNameNoEnding = removeFileEnding(new File(currentFilePath));
                currentPatient = m2Reader.read(fileNameNoEnding);
                updateFields();
                ctUI.showImage(createSlice((String) Objects.requireNonNull(ctUI.getViewBox().getSelectedItem()), ctUI.getSlider().getValue()));
                fileOpened = 1;
                LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully loaded " + currentFilePath + ".");
                LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully loaded " + currentFilePath + ".");

            } else if (selectedFiles.length == 2 && (currentFileName.endsWith(".txt") || currentFileName.endsWith(".bin"))) {
                Musterstadt1Reader m1Reader = Musterstadt1Reader.getInstance();
                File txtFilePath = findFileWithXEnding(chooser.getSelectedFiles(), ".txt");
                File binFilePath = findFileWithXEnding(chooser.getSelectedFiles(), ".bin");
                fileOpened = 2;

                currentPatient = m1Reader.read(removeFileEnding(Objects.requireNonNull(txtFilePath)));
                m1Reader.read(removeFileEnding(Objects.requireNonNull(binFilePath)));
                updateFields();
                ctUI.showImage(createSlice((String) Objects.requireNonNull(ctUI.getViewBox().getSelectedItem()), ctUI.getSlider().getValue()));
                LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully loaded " + txtFilePath + " and " + binFilePath + ".");
                LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully loaded " + txtFilePath + " and " + binFilePath + ".");

            } else {
                LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't load " + currentFilePath + ".");
                LoggerFactory.getLogger("file").printLog(LogState.ERROR, "Couldn't load " + currentFilePath + ".");
                throw new IllegalArgumentException(labels.getString("fileError"));

            }


        }
    }


    /**
     * Save as file.
     * Can be saved as ct or bin/txt, depending on the selected file filter.
     *
     * @throws Exception the exception
     */
    public void saveAsFile() throws Exception {
        editedPatient = getEditedPatient();


        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));


        FileNameExtensionFilter ctFilter = new FileNameExtensionFilter("Musterstadt 1 (*.ct)", "ct");
        FileNameExtensionFilter binTxtFilter = new FileNameExtensionFilter("Musterstadt 2 (*.txt, *.bin)", "txt", "bin");
        chooser.addChoosableFileFilter(ctFilter);
        chooser.addChoosableFileFilter(binTxtFilter);
        chooser.setFileFilter(ctFilter);

        if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            if (chooser.getFileFilter() == ctFilter) {
                Musterstadt1Writer m1Writer = Musterstadt1Writer.getInstance();
                m1Writer.write(editedPatient, removeFileEnding(file));
                currentPatient = editedPatient;
                LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully saved " + file.getName() + ".");
                LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully saved " + file.getName() + ".");
            } else if (chooser.getFileFilter() == binTxtFilter) {
                Musterstadt2Writer m2Writer = Musterstadt2Writer.getInstance();
                m2Writer.write(editedPatient, removeFileEnding(file));
                currentPatient = editedPatient;
                LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully saved " + removeFileEnding(file) + ".txt and " + removeFileEnding(file) + ".bin.");
                LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully saved " + removeFileEnding(file) + ".txt and " + removeFileEnding(file) + ".bin.");
            } else {
                JOptionPane.showMessageDialog(ctUI.getFrame(),
                        labels.getString("fileEnding"),
                        labels.getString("error"),
                        JOptionPane.ERROR_MESSAGE);
                LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't save " + file.getName() + ".");
                LoggerFactory.getLogger("file").printLog(LogState.ERROR, "Couldn't save " + file.getName() + ".");
            }
        }
    }


    /**
     * Save file into the same file.
     *
     * @throws Exception the exception
     */
    public void saveFile() throws Exception {
        editedPatient = getEditedPatient();

        if (fileOpened == 1) {
            Musterstadt1Writer m1writer = Musterstadt1Writer.getInstance();
            m1writer.write(editedPatient, removeFileEnding(new File(currentFilePath)));
            currentPatient = editedPatient;
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully saved " + currentFileName + ".");
            LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully saved " + currentFileName + ".");
        } else if (fileOpened == 2) {
            Musterstadt2Writer m2writer = Musterstadt2Writer.getInstance();
            m2writer.write(editedPatient, removeFileEnding(new File(currentFileName)));
            currentPatient = editedPatient;
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully saved " + currentFileName + ".txt and " + currentFileName + ".bin.");
            LoggerFactory.getLogger("file").printLog(LogState.INFO, "Successfully saved " + currentFileName + ".txt and " + currentFileName + ".bin.");
        }
    }

    /**
     * Helper method that gets edited patient from the (changed) UI fields.
     * @return edited patient
     */

    private PatientData getEditedPatient() {
        editedPatient = new PatientData();
        editedPatient.setId(ctUI.getIdField());

        String uiBirth = ctUI.getBirthdateField();
        LocalDate date = DateUtil.parseFromLocale(uiBirth, currentLocale);
        String stored = DateUtil.formatForStorage(date);
        editedPatient.setBirthdate(stored);

        editedPatient.setHeight(ctUI.getHeightField());
        editedPatient.setWeight(ctUI.getWeightField());
        editedPatient.setName(ctUI.getNameField());
        editedPatient.setImageId(ctUI.getImageField());
        editedPatient.setDimensions(currentPatient.getDimx(), currentPatient.getDimy(), currentPatient.getDimz());
        editedPatient.setValues(currentPatient.getValues());
        return editedPatient;
    }


    /**
     * Helper method to update fields in the UI with the current patient data.
     * Used when loading a new patient.
     */
    private void updateFields() {

        ctUI.setNameField(currentPatient.getName());
        ctUI.setIdField(currentPatient.getId());
        ctUI.setImageField(currentPatient.getImageId());

        String storedBirthdate = currentPatient.getBirthdate();
        LocalDate date = DateUtil.parseFromStorage(storedBirthdate);
        String display = DateUtil.formatForLocale(date, currentLocale);
        ctUI.setBirthdateField(display);

        ctUI.setHeightField(currentPatient.getHeight());
        ctUI.setWeightField(currentPatient.getWeight());
    }

    /**
     * Helper method that removes the file ending from the given file.
     *
     * @param file the file
     * @return the file name as the absolute path without ending
     */
    private String removeFileEnding(File file) {
        if (file.getName().endsWith(".txt")) {

            return file.getAbsolutePath().replace(".txt", "");

        } else if (file.getName().endsWith(".bin")) {

            return file.getAbsolutePath().replace(".bin", "");

        } else if (file.getName().endsWith(".ct")) {

            return file.getAbsolutePath().replace(".ct", "");
        }
        return file.getAbsolutePath();
    }

/**
     * Helper method that finds a file with the specified ending in the given array of files.
     *
     * @param files     the files
     * @param extension the extension (e.g., ".txt", ".bin")
     * @return the file with the specified ending, or null if not found
     */
    private File findFileWithXEnding(File[] files, String extension) {
        extension = extension.toLowerCase();

        for (File file : files) {
            if (file.getName().toLowerCase().endsWith(extension)) {
                return file;
            }
        }
        return null;
    }

    /**
     * Creates a slice buffered image in the specified view at the given index.
     *
     *
     * @param viewChoice Frontal, Sagittal or Horizontal
     * @param index  the index of the slice
     * @return the buffered image
     * @throws Exception the exception
     */
    public BufferedImage createSlice(String viewChoice, int index) throws Exception {
        int width = 0;
        int height = 0;

        switch (viewChoice) {
            case "Frontal":
                width = currentPatient.getDimx();
                height = currentPatient.getDimz();
                ctUI.getSlider().setMaximum(currentPatient.getDimy() - 1);
                break;
            case "Sagittal":
                width = currentPatient.getDimy();
                height = currentPatient.getDimz();
                ctUI.getSlider().setMaximum(currentPatient.getDimx() - 1);
                break;
            case "Horizontal":
                width = currentPatient.getDimx();
                height = currentPatient.getDimy();
                ctUI.getSlider().setMaximum(currentPatient.getDimz() - 1);
                break;
        }

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_USHORT_GRAY);
        short[] buffer = ((DataBufferUShort) img.getRaster().getDataBuffer()).getData();
        int p = 0;

        switch (viewChoice) {
            case "Frontal":
                for (int z = 0; z < height; z++) {
                    for (int x = 0; x < width; x++) {
                        buffer[p++] = (short) (currentPatient.getValue(x, index, height - 1 - z) * 256);
                    }
                }
                break;
            case "Sagittal":
                for (int z = 0; z < height; z++) {
                    for (int y = 0; y < width; y++) {
                        buffer[p++] = (short) (currentPatient.getValue(index, y, height - 1 - z) * 256);
                    }
                }
                break;
            case "Horizontal":
                for (int y = 0; y < height; y++) {
                    for (int x = 0; x < width; x++) {
                        buffer[p++] = (short) (currentPatient.getValue(x, height - y - 1, index) * 256);
                    }
                }
                break;
        }
        return img;
    }
}

