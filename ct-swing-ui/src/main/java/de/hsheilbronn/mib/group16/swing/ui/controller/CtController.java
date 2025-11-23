package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;
import de.hsheilbronn.mib.group16.converter.PatientData;

import javax.swing.*;
import java.awt.*;

public class CtController {
    CtUI ctUI;

    public CtController(CtUI ui) {

        this.ctUI = ui;
        initController();
    }


    /**
     * initController method to put functionality into the Cryptor
     */
    private void initController() {
        //clear output and input
        ctUI.getClearMenuItem().addActionListener(e -> {
            ctUI.setNameField("");
            ctUI.setBirthdateField("");
            ctUI.clearHeightField();
            ctUI.clearWeightField();
            ctUI.setIdField("");
            ctUI.setImageField("");

        });


        //Close the application
        ctUI.getQuitMenuItem().addActionListener(e -> {
            System.exit(0);

        });

        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(ctUI.getFrame());
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    PatientData loadedData;


                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        });

        // Save As File
        ctUI.getSaveMenuItem().addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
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
//            JOptionPane.showMessageDialog(ctUI.getFrame(), "Autor: Mariam Alsharef\nVersion: 1.0");
//
//        });
    }

}
