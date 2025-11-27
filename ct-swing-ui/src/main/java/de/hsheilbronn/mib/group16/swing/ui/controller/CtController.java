package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.converter.*;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import java.io.File;
import java.util.Locale;
import java.util.ResourceBundle;

public class CtController {
    CtUI ctUI;

    public CtController(CtUI ui) {
        this.ctUI = ui;
        initController();
    }


    private void initController() {
        PatientData editedPatient = new PatientData();
        editedPatient.setId(ctUI.getIdField());
        editedPatient.setBirthdate(ctUI.getBirthdateField());
        editedPatient.setHeight(ctUI.getHeightField());
        editedPatient.setWeight(ctUI.getWeightField());
        editedPatient.setName(ctUI.getNameField());
        editedPatient.setImageId(ctUI.getImageField());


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
            chooser.setCurrentDirectory(new File(System.getProperty(".")));
            chooser.setMultiSelectionEnabled(true);

            int result = chooser.showOpenDialog(ctUI.getFrame());
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String fileName = chooser.getName();

                    if (chooser.getSelectedFiles().length == 1 && fileName.endsWith(".ct")) {
                        Musterstadt2Reader m2Reader = Musterstadt2Reader.getInstance();
                        String fileNameNoEnding = fileName.replace(".ct", "");

                        m2Reader.read(fileNameNoEnding);

                    } else if (chooser.getSelectedFiles().length == 2 && (fileName.endsWith(".txt") || fileName.endsWith(".bin"))) {
                        Musterstadt1Reader m1Reader = Musterstadt1Reader.getInstance();
                        File txtFile = findFileWithXEnding(chooser.getSelectedFiles(), ".txt");
                        File binFile = findFileWithXEnding(chooser.getSelectedFiles(), ".bin");

                        assert txtFile != null;
                        m1Reader.read(txtFile.getName().replace(".txt", ""));
                        assert binFile != null;
                        m1Reader.read(binFile.getName().replace(".bin", ""));

                    } else {
                        throw new IllegalArgumentException("Wrong file or file is null");
                    }


                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        });

        // Save As File
        //Needs two separate Buttons eg save to Musterstadt 1 and Musterstadt 2 or msg dialog?
//        ctUI.getSaveMenuItem().addActionListener(e -> {
//            JFileChooser chooser = new JFileChooser();
//            chooser.setCurrentDirectory(new File(System.getProperty(".")));
//            if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
//                try {
//                    PatientData editedPatient = new PatientData();
//                    editedPatient.setId(ctUI.getIdField());
//                    editedPatient.setBirthdate(ctUI.getBirthdateField());
//                    editedPatient.setHeight(ctUI.getHeightField());
//                    editedPatient.setWeight(ctUI.getWeightField());
//                    editedPatient.setName(ctUI.getNameField());
//                    editedPatient.setImageId(ctUI.getImageField());
//                } catch (Exception exception) {
//                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        });

        ctUI.getSaveMenuItem().addActionListener(e -> {

        });

        ctUI.getSaveAsMenuItem().addActionListener(e -> {
            ResourceBundle bundle = ResourceBundle.getBundle("MessageBundle_en.properties"); //?
            String[] options = {"Musterstadt 1 (bin/txt)", "Musterstadt 2 (ct)"};
            int result = JOptionPane.showOptionDialog(ctUI.getFrame(),
                    bundle.getString("saveAs"), bundle.getString("saveAs"),
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

            if (result == 0) {
                JFileChooser chooser = new JFileChooser();
                chooser.setCurrentDirectory(new File(System.getProperty(".")));


                if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {

                    try {

                        Musterstadt1Writer m1Writer = Musterstadt1Writer.getInstance();
                        m1Writer.write(editedPatient, chooser.getName());


                    } catch (Exception exception) {
                    }

                }
            } else if (result == 1) {
                JFileChooser chooser = new JFileChooser();
                chooser.setCurrentDirectory(new File(System.getProperty(".")));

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


}
