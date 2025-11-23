package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;
import de.hsheilbronn.mib.group16.converter.PatientData;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class CtController {
    CtUI ctUI;

    public CtController(CtUI ui) {

        this.ctUI = ui;
        initController();
    }



    private void initController() {
        //clear output and input
        ctUI.getClearMenuItem().addActionListener(e -> {
         ctUI.clearAllFields();

        });


        //Close the application
        ctUI.getQuitMenuItem().addActionListener(e -> {
            System.exit(0);

        });

        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty(".")));
            int result = chooser.showOpenDialog(ctUI.getFrame());
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    File selectedFile = chooser.getSelectedFile();
                    String filePath= selectedFile.getAbsolutePath();
                    PatientData loadedData;


                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        });

        // Save As File
        ctUI.getSaveMenuItem().addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty(".")));
            if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
                try {
                    PatientData editedPatient = new PatientData();
                    editedPatient.setId(ctUI.getIdField());
                    editedPatient.setBirthdate(ctUI.getBirthdateField());
                    editedPatient.setHeight(ctUI.getHeightField());
                    editedPatient.setWeight(ctUI.getWeightField());
                    editedPatient.setName(ctUI.getNameField());
                    editedPatient.setImageId(ctUI.getImageField());


                    //java.nio.file.Files.writeString(chooser.getSelectedFile().toPath(), ctUI.());

                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

//        //Shows About: Author and Version
//        ctUI.getAboutMenuItem().addActionListener(e -> {
//            JOptionPane.showMessageDialog(ctUI.getFrame(), "Autor: Iman , Mariam Alsharef\nGroup 16\nVersion: 1.0");
//
//        });
    }

}
