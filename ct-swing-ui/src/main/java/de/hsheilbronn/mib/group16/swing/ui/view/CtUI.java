package de.hsheilbronn.mib.group16.swing.ui.view;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

/**
 * The{@code CtUI} class represents the graphical user interface of the CT Viewer application.
 */
public class CtUI {
    private final JFrame frame;
    private final JMenu fileMenu, otherMenu, languageMenu;
    private final JMenuItem loadMenuItem, saveMenuItem, saveAsMenuItem, quitMenuItem, clearMenuItem, englishMenuItem, germanMenuItem, aboutMenuItem;
    private final JLabel patientData, name, birthdate, weight, height, id, image, chooseView;
    private final JSlider slider;
    private final JComboBox<String> viewBox;
    private final JTextField nameField, birthdateField, weightField, heightField, idField, imageField;
    private final JPanel mainPanel, infoPanel, imagePanel, viewPanel, patientPanel;


    /**
     * Instantiates a new Ct ui.
     *
     * @param bundle the resource bundle for localization
     */
    public CtUI(ResourceBundle bundle) {
        // test
        this.frame = new JFrame("CT Viewer");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        fileMenu = new JMenu(bundle.getString("file"));
        otherMenu = new JMenu(bundle.getString("other"));
        languageMenu = new JMenu(bundle.getString("changeLang"));

        loadMenuItem = new JMenuItem(bundle.getString("load"));
        saveMenuItem = new JMenuItem(bundle.getString("save"));
        saveAsMenuItem = new JMenuItem(bundle.getString("saveAs"));
        quitMenuItem = new JMenuItem(bundle.getString("quit"));
        clearMenuItem = new JMenuItem(bundle.getString("clear"));
        germanMenuItem = new JMenuItem(bundle.getString("german"));
        englishMenuItem = new JMenuItem(bundle.getString("english"));
        aboutMenuItem = new JMenuItem(bundle.getString("about"));

        patientData = new JLabel(bundle.getString("patientData"));
        patientData.setAlignmentX(Component.CENTER_ALIGNMENT);
        name = new JLabel(bundle.getString("name"));
        birthdate = new JLabel(bundle.getString("birthdate"));
        weight = new JLabel(bundle.getString("weight"));
        height = new JLabel(bundle.getString("height"));
        id = new JLabel(bundle.getString("id"));
        image = new JLabel(bundle.getString("image"));
        chooseView = new JLabel(bundle.getString("chooseView"));

        nameField = new JTextField();
        birthdateField = new JTextField();
        weightField = new JTextField();
        heightField = new JTextField();
        idField = new JTextField();
        imageField = new JTextField();

        Dimension fieldSize = new Dimension(130, 20);
        nameField.setPreferredSize(fieldSize);
        birthdateField.setPreferredSize(fieldSize);
        weightField.setPreferredSize(fieldSize);
        heightField.setPreferredSize(fieldSize);
        idField.setPreferredSize(fieldSize);
        imageField.setPreferredSize(fieldSize);

        Dimension labelSize = new Dimension(100, 25);
        name.setPreferredSize(labelSize);
        birthdate.setPreferredSize(labelSize);
        weight.setPreferredSize(labelSize);
        height.setPreferredSize(labelSize);
        id.setPreferredSize(labelSize);
        image.setPreferredSize(labelSize);

        mainPanel = new JPanel();
        patientPanel = new JPanel();
        viewPanel = new JPanel();
        imagePanel = new JPanel();
        imagePanel.setPreferredSize(new Dimension(400, 400));
        imagePanel.setMinimumSize(new Dimension(400, 400));
        imagePanel.setLayout(new GridBagLayout());
        infoPanel = new JPanel();

        slider = new JSlider(0, 255, 0);
        String[] views = {bundle.getString("frontalView"), bundle.getString("sagittalView"), bundle.getString("horizontalView")};
        viewBox = new JComboBox<>(views);

        buildUI();
    }

    /**
     *  Builds the user interface components and layout.
     */
    private void buildUI() {
        JMenuBar menuBar = new JMenuBar();

        fileMenu.add(loadMenuItem);
        fileMenu.add(saveMenuItem);
        fileMenu.add(saveAsMenuItem);
        fileMenu.add(clearMenuItem);

        otherMenu.add(aboutMenuItem);
        otherMenu.add(quitMenuItem);

        languageMenu.add(englishMenuItem);
        languageMenu.add(germanMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(languageMenu);
        menuBar.add(otherMenu);

        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(imagePanel, gbc);

        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.add(patientData);
        infoPanel.add(Box.createVerticalStrut(15));

        patientPanel.setLayout(new GridLayout(6, 2, 0, 15));
        patientPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        patientPanel.add(name);
        patientPanel.add(nameField);
        patientPanel.add(birthdate);
        patientPanel.add(birthdateField);
        patientPanel.add(weight);
        patientPanel.add(weightField);
        patientPanel.add(height);
        patientPanel.add(heightField);
        patientPanel.add(id);
        patientPanel.add(idField);
        patientPanel.add(image);
        patientPanel.add(imageField);

        patientPanel.setMaximumSize(patientPanel.getPreferredSize());
        patientPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        infoPanel.add(patientPanel);

        gbc.gridx = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(infoPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 50, 0);
        mainPanel.add(slider, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 0;
        viewPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        viewPanel.add(chooseView);
        viewPanel.add(viewBox);
        mainPanel.add(viewPanel, gbc);

        frame.setJMenuBar(menuBar);
        frame.add(mainPanel);
        frame.setVisible(true);
    }


    public String getBirthdateField() {
        return birthdateField.getText();
    }


    public void setBirthdateField(String birthdateField) {
        this.birthdateField.setText(birthdateField);
    }

    public JMenuItem getClearMenuItem() {
        return clearMenuItem;
    }

    public JMenuItem getEnglishMenuItem() {
        return englishMenuItem;
    }


    public JFrame getFrame() {
        return frame;
    }


    public JMenuItem getGermanMenuItem() {
        return germanMenuItem;
    }


    public int getHeightField() {
        return heightField.getText().isEmpty() ? 0 : Integer.parseInt(heightField.getText());
    }


    public void setHeightField(int heightField) {
        this.heightField.setText(String.valueOf(heightField));
    }


    public String getIdField() {
        return idField.getText();
    }


    public void setIdField(String idField) {
        this.idField.setText(idField);
    }


    public String getImageField() {
        return imageField.getText();
    }


    public void setImageField(String imageField) {
        this.imageField.setText(imageField);
    }


    public JMenuItem getLoadMenuItem() {
        return loadMenuItem;
    }


    public String getNameField() {
        return nameField.getText();
    }


    public void setNameField(String nameField) {
        this.nameField.setText(nameField);
    }


    public JMenuItem getQuitMenuItem() {
        return quitMenuItem;
    }


    public JMenuItem getSaveAsMenuItem() {
        return saveAsMenuItem;
    }


    public JMenuItem getSaveMenuItem() {
        return saveMenuItem;
    }


    public JSlider getSlider() {
        return slider;
    }


    public JComboBox<String> getViewBox() {
        return viewBox;
    }

    public int getWeightField() {
        return weightField.getText().isEmpty() ? 0 : Integer.parseInt(weightField.getText());
    }


    public void setWeightField(int weightField) {
        this.weightField.setText(String.valueOf(weightField));
    }


    public JMenuItem getAboutMenuItem() {
        return aboutMenuItem;
    }

    /**
     * Clear all fields.
     */
    public void clearAllFields() {
        weightField.setText("");
        heightField.setText("");
        setBirthdateField("");
        setIdField("");
        setImageField("");
        setNameField("");

    }

    /**
     * Updates all label to the wanted language
     *
     * @param labels the resource bundle containing the localized strings
     */
    public void updateLocale(ResourceBundle labels) {

        fileMenu.setText(labels.getString("file"));
        otherMenu.setText(labels.getString("other"));
        languageMenu.setText(labels.getString("changeLang"));

        loadMenuItem.setText(labels.getString("load"));
        saveMenuItem.setText(labels.getString("save"));
        saveAsMenuItem.setText(labels.getString("saveAs"));
        quitMenuItem.setText(labels.getString("quit"));
        clearMenuItem.setText(labels.getString("clear"));
        germanMenuItem.setText(labels.getString("german"));
        englishMenuItem.setText(labels.getString("english"));
        aboutMenuItem.setText(labels.getString("about"));

        patientData.setText(labels.getString("patientData"));
        name.setText(labels.getString("name"));
        birthdate.setText(labels.getString("birthdate"));
        weight.setText(labels.getString("weight"));
        height.setText(labels.getString("height"));
        id.setText(labels.getString("id"));
        image.setText(labels.getString("image"));
        chooseView.setText(labels.getString("chooseView"));
    }

    /**
     * Show image of the given ct scan slice.
     *
     * @param img the BufferedImage to be displayed
     */
    public void showImage(BufferedImage img) {
        imagePanel.removeAll();

        int panelW = imagePanel.getWidth();
        int panelH = imagePanel.getHeight();

        if (panelW <= 0 || panelH <= 0) {
            Dimension pref = imagePanel.getPreferredSize();
            panelW = pref.width;
            panelH = pref.height;
        }

        double scale = Math.min(
                panelW / (double) img.getWidth(),
                panelH / (double) img.getHeight()
        );

        int newW = (int) (img.getWidth() * scale);
        int newH = (int) (img.getHeight() * scale);

        Image scaled = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaled));

        imagePanel.add(imageLabel, new GridBagConstraints());

        imagePanel.revalidate();
        imagePanel.repaint();
    }


}


