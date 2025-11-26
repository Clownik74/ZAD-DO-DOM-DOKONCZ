import javax.swing.*;
import java.awt.*;


public class GlownyView extends JFrame {
    public JTextField poleLogin;
    public JPasswordField poleHaslo;
    public JButton btnZaloguj;
    public JLabel lblStatus;


    public GlownyView() {
        setTitle("System Logowania");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        poleLogin = new JTextField(15);
        poleHaslo = new JPasswordField(15);
        btnZaloguj = new JButton("Zaloguj");
        lblStatus = new JLabel(" ");


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));
        panel.add(new JLabel("Login:"));
        panel.add(poleLogin);
        panel.add(new JLabel("Hasło:"));
        panel.add(poleHaslo);


        add(panel, BorderLayout.CENTER);
        add(btnZaloguj, BorderLayout.SOUTH);
        add(lblStatus, BorderLayout.NORTH);
    }
}