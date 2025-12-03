package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.swing.ui.model.CtModel;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import java.util.Locale;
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
            ctModel.setLocale(Locale.ENGLISH);
        });

        ctUI.getGermanMenuItem().addActionListener(e -> {

            labels = ResourceBundle.getBundle("MessageBundle", Locale.GERMANY);
            ctUI.updateLocale(labels);
            ctModel.setLocale(Locale.GERMANY);
        });


        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> {
            try {
                ctModel.loadFile();

            } catch (Exception exception) {
                JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("error") + ": " + labels.getString("loadError"),
                        labels.getString("error"), JOptionPane.ERROR_MESSAGE);
            }
        });


        //Save edited data in the same file
        ctUI.getSaveMenuItem().addActionListener(e -> {
            try {
                ctModel.saveFile();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ctUI.getFrame(),
                        labels.getString("saveError"),
                        labels.getString("error"),
                        JOptionPane.ERROR_MESSAGE);
            }
        });


        //Save edited data as
        ctUI.getSaveAsMenuItem().addActionListener(e -> {
            try {
                ctModel.saveAsFile();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ctUI.getFrame(),
                        labels.getString("saveError") + ex.getMessage(),
                        labels.getString("error"),
                        JOptionPane.ERROR_MESSAGE);
            }


        });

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
