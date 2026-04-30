package com.mycompany.library;

import javax.swing.SwingUtilities;

public class Library {

    public static void main(String[] args) {
        // Launch the GUI on the Event Dispatch Thread (Swing best practice)
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}