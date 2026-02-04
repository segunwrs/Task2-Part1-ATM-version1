import gui.ATMSystemApp;

/**
 * Main entry point for ATM System - Version 1
 */
public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            ATMSystemApp app = new ATMSystemApp();
            app.setVisible(true);
        });
    }
}
