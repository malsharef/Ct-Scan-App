package de.hsheilbronn.mib.group16.runtime;

import de.hsheilbronn.mib.group16.swing.ui.controller.CtController;
import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Main class to run the CTViewer Application.
 */
public class Main {

    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        ResourceBundle bundle = ResourceBundle.getBundle("MessageBundle", locale);
        CtUI ctUI = new CtUI(bundle);
        CtController c = new CtController(ctUI);

    }
}
