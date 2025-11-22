package de.hsheilbronn.mib.group16.runtime;

import de.hsheilbronn.mib.group16.swing.ui.view.CtUI;

import java.util.Locale;
import java.util.ResourceBundle;

public class Main {
    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        ResourceBundle bundle = ResourceBundle.getBundle("MessageBundle", locale);
        CtUI ctUI = new CtUI(bundle);
    }
}
