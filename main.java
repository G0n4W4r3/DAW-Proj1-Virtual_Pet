import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import code.pet;

public class main {
    public static final String APP_NAME = "Virtual Pets : Nous Colls";

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {

            // Create the main window
            JFrame frame = new JFrame(APP_NAME);
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null); //Center
            frame.setVisible(true);
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        });
    }
}