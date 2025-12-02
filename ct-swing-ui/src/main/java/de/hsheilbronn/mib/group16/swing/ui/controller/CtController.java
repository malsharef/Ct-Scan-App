package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.swing.ui.model.CtModel;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.ResourceBundle;

public class CtController {
    CtUI ctUI;
    CtModel ctModel;
    private ResourceBundle labels;


    public CtController(CtUI ui) {
        this.ctUI = ui;
        this.ctModel = new CtModel(ui);
        labels = ResourceBundle.getBundle("MessageBundle", Locale.getDefault());
        initController();
    }


    private void initController() {


        //clear output and input
        ctUI.getClearMenuItem().addActionListener(e -> ctUI.clearAllFields());


        ctUI.getEnglishMenuItem().addActionListener(e -> {
            labels = ResourceBundle.getBundle("MessageBundle", Locale.ENGLISH);
            ctUI.updateLocale(labels);
        });

        ctUI.getGermanMenuItem().addActionListener(e -> {

            labels = ResourceBundle.getBundle("MessageBundle", Locale.GERMANY);
            ctUI.updateLocale(labels);
        });


        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> ctModel.loadFile());


        //Save edited data in the same file
        ctUI.getSaveMenuItem().addActionListener(e -> ctModel.saveFile());


        //Save edited data as
        ctUI.getSaveAsMenuItem().addActionListener(e -> ctModel.saveAsFile());


//            ResourceBundle bundle = ResourceBundle.getBundle("MessageBundle"); //?
//            String[] options = {"Musterstadt 1 (ct)", "Musterstadt 2 (bin/txt)"};
//            int result = JOptionPane.showOptionDialog(ctUI.getFrame(),
//                    bundle.getString("saveAs"), bundle.getString("saveAs"),
//                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
//
//
//            if (result == 0) { //bin/txt
//                JFileChooser chooser = new JFileChooser();
//                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
//                if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
//                    try {
//                        Musterstadt1Writer m1Writer = Musterstadt1Writer.getInstance();
//                        m1Writer.write(editedPatient, chooser.getName());
//                    } catch (Exception exception) {
//                        JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(),
//                                "Error", JOptionPane.ERROR_MESSAGE);
//
//                    }
//                }
//            } else if (result == 1) { //ct
//                JFileChooser chooser = new JFileChooser();
//                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
//
//                if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
//                    try {
//                        Musterstadt2Writer m2Writer = Musterstadt2Writer.getInstance();
//                        m2Writer.write(editedPatient, chooser.getName());
//                    } catch (Exception exception) {
//                        JOptionPane.showMessageDialog(ctUI.getFrame(), "Error: " + exception.getMessage(),
//                                "Error", JOptionPane.ERROR_MESSAGE);
//                    }
//                }
//            }


        //Shows About: Author and Version
        ctUI.getAboutMenuItem().addActionListener(e -> JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("author") + ": Iman Abou El-Komboz, Mariam Alsharef\nGroup 16\nVersion: 1.0"));

        //Close the application
        ctUI.getQuitMenuItem().addActionListener(e -> System.exit(0));

        ctUI.getViewBox().addActionListener(e -> {
            ctUI.getSlider().setValue(0);
            try {
                ctUI.showImage(ctModel.createSlice((String) Objects.requireNonNull(ctUI.getViewBox().getSelectedItem()), ctUI.getSlider().getValue()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("noLoadedFile"), labels.getString("warn"), JOptionPane.WARNING_MESSAGE);
            }
        });

        ctUI.getSlider().addChangeListener(e -> {
            try {
                ctUI.showImage(ctModel.createSlice((String) ctUI.getViewBox().getSelectedItem(), ctUI.getSlider().getValue()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("noLoadedFile"), labels.getString("warn"), JOptionPane.WARNING_MESSAGE);
            }
        });

    }


}
