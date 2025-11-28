package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.converter.*;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import java.io.File;
import java.util.Locale;
import java.util.ResourceBundle;

public class CtController {
    CtUI ctUI;
    private int fileOpened = 0;
    private String currentFileName;
    private PatientData editedPatient;
    private PatientData currentPatient;


    public CtController(CtUI ui) {
        this.ctUI = ui;
        initController();
    }


    private void initController() {


        //clear output and input
        ctUI.getClearMenuItem().addActionListener(e -> {
            ctUI.clearAllFields();

        });


        ctUI.getEnglishMenuItem().addActionListener(e -> {

            ResourceBundle labels = ResourceBundle.getBundle("CustomerBundle", Locale.ENGLISH);


        });

        ctUI.getGermanMenuItem().addActionListener(e -> {

            ResourceBundle labels = ResourceBundle.getBundle("CustomerBundle", Locale.GERMANY);


        });


        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
            chooser.setMultiSelectionEnabled(true);


            int result = chooser.showOpenDialog(ctUI.getFrame());
            File[] selectedFiles = chooser.getSelectedFiles();
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String fileName = chooser.getSelectedFile().getAbsolutePath();
                    currentFileName = chooser.getSelectedFile().getName();


                    if (selectedFiles.length == 1 && chooser.getSelectedFile().getName().endsWith(".ct")) {
                        Musterstadt2Reader m2Reader = Musterstadt2Reader.getInstance();
                        String fileNameNoEnding = fileName.replace(".ct", "");
                        currentPatient = m2Reader.read(fileNameNoEnding);
                        updateFields();
                        fileOpened = 1;

                    } else if (selectedFiles.length == 2 && (fileName.endsWith(".txt") || fileName.endsWith(".bin"))) {
                        Musterstadt1Reader m1Reader = Musterstadt1Reader.getInstance();
                        File txtFile = findFileWithXEnding(chooser.getSelectedFiles(), ".txt");
                        File binFile = findFileWithXEnding(chooser.getSelectedFiles(), ".bin");
                        fileOpened = 2;


                        assert txtFile != null;
                        currentPatient = m1Reader.read(txtFile.getName().replace(".txt", ""));
                        assert binFile != null;
                        m1Reader.read(binFile.getName().replace(".bin", ""));
                        updateFields();

                    } else {
                        throw new IllegalArgumentException("Wrong file or file is null");
                    }

                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);


                }
            }

        });

        ctUI.getSaveMenuItem().addActionListener(e -> {
            editedPatient = new PatientData();
            editedPatient.setId(ctUI.getIdField());
            editedPatient.setBirthdate(ctUI.getBirthdateField());
            editedPatient.setHeight(ctUI.getHeightField());
            editedPatient.setWeight(ctUI.getWeightField());
            editedPatient.setName(ctUI.getNameField());
            editedPatient.setImageId(ctUI.getImageField());

            if (fileOpened == 1) {
                Musterstadt2Writer m2writer = Musterstadt2Writer.getInstance();
                m2writer.write(editedPatient, currentFileName);

            } else if (fileOpened == 2) {
                Musterstadt1Writer m1writer = Musterstadt1Writer.getInstance();
                m1writer.write(editedPatient, currentFileName);
            }

        });

        ctUI.getSaveAsMenuItem().addActionListener(e -> {
            editedPatient = new PatientData();
            editedPatient.setId(ctUI.getIdField());
            editedPatient.setBirthdate(ctUI.getBirthdateField());
            editedPatient.setHeight(ctUI.getHeightField());
            editedPatient.setWeight(ctUI.getWeightField());
            editedPatient.setName(ctUI.getNameField());
            editedPatient.setImageId(ctUI.getImageField());

            ResourceBundle bundle = ResourceBundle.getBundle("MessageBundle", Locale.GERMANY); //?
            String[] options = {"Musterstadt 1 (bin/txt)", "Musterstadt 2 (ct)"};
            int result = JOptionPane.showOptionDialog(ctUI.getFrame(),
                    bundle.getString("saveAs"), bundle.getString("saveAs"),
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);


            if (result == 0) { //bin/txt
                JFileChooser chooser = new JFileChooser();
                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
                if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
                    try {
                        Musterstadt1Writer m1Writer = Musterstadt1Writer.getInstance();
                        m1Writer.write(editedPatient, chooser.getName());
                    } catch (Exception exception) {
                    }
                }


            } else if (result == 1) { //ct
                JFileChooser chooser = new JFileChooser();
                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

                if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
                    try {
                        Musterstadt2Writer m2Writer = Musterstadt2Writer.getInstance();
                        m2Writer.write(editedPatient, chooser.getName());
                    } catch (Exception exception) {
                    }
                }
            }
        });


        //Shows About: Author and Version
        ctUI.getAboutMenuItem().addActionListener(e -> {
            JOptionPane.showMessageDialog(ctUI.getFrame(), "Autor: Iman Abou El-Komboz, Mariam Alsharef\nGroup 16\nVersion: 1.0");

        });

        //Close the application
        ctUI.getQuitMenuItem().addActionListener(e -> {
            System.exit(0);

        });

    }

    private File findFileWithXEnding(File[] files, String extension) {
        extension = extension.toLowerCase();

        for (File file : files) {
            if (file.getName().toLowerCase().endsWith(extension)) {
                return file;
            }
        }
        return null;
    }

    private void updateFields() {

        ctUI.setNameField(currentPatient.getName());
        ctUI.setIdField(currentPatient.getId());
        ctUI.setImageField(currentPatient.getImageId());
        ctUI.setBirthdateField(currentPatient.getBirthdate());
        ctUI.setHeightField(currentPatient.getHeight());
        ctUI.setWeightField(currentPatient.getWeight());
    }

}
