package de.hsheilbronn.mib.group16.swing.ui.controller;

import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.converter.*;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

public class CtController {
    CtUI ctUI;
    private int fileOpened = 0;
    private String currentFileName;
    private PatientData editedPatient;
    private PatientData currentPatient;
    private ResourceBundle labels;


    public CtController(CtUI ui) {
        this.ctUI = ui;
        labels = ResourceBundle.getBundle("MessageBundle", Locale.getDefault());
        initController();
    }


    private void initController() {


        //clear output and input
        ctUI.getClearMenuItem().addActionListener(e -> {
            ctUI.clearAllFields();

        });


        ctUI.getEnglishMenuItem().addActionListener(e -> {
            labels = ResourceBundle.getBundle("MessageBundle", Locale.ENGLISH);
            ctUI.updateLocale(labels);
        });

        ctUI.getGermanMenuItem().addActionListener(e -> {

            labels = ResourceBundle.getBundle("MessageBundle", Locale.GERMANY);
            ctUI.updateLocale(labels);
        });


        //Open file into PatientData
        ctUI.getLoadMenuItem().addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
            chooser.setMultiSelectionEnabled(true);
            FileNameExtensionFilter ctFilter = new FileNameExtensionFilter("Musterstadt 2 (*.ct)", "ct");
            FileNameExtensionFilter binTxtFilter = new FileNameExtensionFilter("Musterstadt 1 (*.txt, *.bin)", "txt", "bin");
            chooser.addChoosableFileFilter(ctFilter);
            chooser.addChoosableFileFilter(binTxtFilter);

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
                        File txtFilePath = findFileWithXEnding(chooser.getSelectedFiles(), ".txt");
                        File binFilePath = findFileWithXEnding(chooser.getSelectedFiles(), ".bin");
                        fileOpened = 2;

                        currentPatient = m1Reader.read(removeFileEnding(Objects.requireNonNull(txtFilePath)));
                        m1Reader.read(removeFileEnding(Objects.requireNonNull(binFilePath)));
                        updateFields();

                    } else {
                        LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Wrong file chosen");
                        throw new IllegalArgumentException(labels.getString("fileError"));

                    }

                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("error") + ": " + exception.getMessage(),
                            labels.getString("error"), JOptionPane.ERROR_MESSAGE);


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


            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));


            FileNameExtensionFilter ctFilter = new FileNameExtensionFilter("Musterstadt 2 (*.ct)", "ct");
            FileNameExtensionFilter binTxtFilter = new FileNameExtensionFilter("Musterstadt 1 (*.txt, *.bin)", "txt", "bin");
            chooser.addChoosableFileFilter(ctFilter);
            chooser.addChoosableFileFilter(binTxtFilter);
            chooser.setFileFilter(ctFilter);

            if (chooser.showSaveDialog(ctUI.getFrame()) == JFileChooser.APPROVE_OPTION) {
                try {
                    File file = chooser.getSelectedFile();

                    if (chooser.getFileFilter() == ctFilter ) {
                        Musterstadt1Writer m1Writer = Musterstadt1Writer.getInstance();
                        m1Writer.write(editedPatient, removeFileEnding(file));
                    } else if (chooser.getFileFilter()== binTxtFilter ) {
                        Musterstadt2Writer m2Writer = Musterstadt2Writer.getInstance();
                        m2Writer.write(editedPatient, removeFileEnding(file));
                    } else {
                        JOptionPane.showMessageDialog(ctUI.getFrame(),
                                labels.getString("fileEnding"),
                                labels.getString("error"),
                                JOptionPane.ERROR_MESSAGE);
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ctUI.getFrame(),
                             labels.getString("saveError") + ex.getMessage(),
                            labels.getString("error"),
                            JOptionPane.ERROR_MESSAGE);
                }
            }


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
        });


        //Shows About: Author and Version
        ctUI.getAboutMenuItem().addActionListener(e -> {
            JOptionPane.showMessageDialog(ctUI.getFrame(), labels.getString("author") + ": Iman Abou El-Komboz, Mariam Alsharef\nGroup 16\nVersion: 1.0");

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


}
