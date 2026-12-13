
import gui.HospitalGUI;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HospitalGUI hospitalGUI = new HospitalGUI();

            hospitalGUI.setVisible(true);
        });
    }
}
