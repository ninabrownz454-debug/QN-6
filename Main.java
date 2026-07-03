import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MemberRegistrationGUI gui = new MemberRegistrationGUI();
            gui.setVisible(true);
        });
    }
}
