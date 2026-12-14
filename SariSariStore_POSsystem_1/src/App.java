import javax.swing.SwingUtilities;
import ui.*;


public class App {
    public static void main(String[] args) {
        // Start Swing on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new SariSariFrame().setVisible(true));
    }
}