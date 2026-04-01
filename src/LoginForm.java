import javax.swing.*;
import java.awt.Image;
import javax.swing.ImageIcon;

public class LoginForm extends JFrame {

    private JPanel panel1;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel imageLabel;

    public LoginForm() {
        setTitle("Login System");
        setContentPane(panel1);
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🔥 RESIZE IMAGE HERE
        ImageIcon icon = (ImageIcon) imageLabel.getIcon();
        Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));

        // LOGIN BUTTON ACTION
        loginButton.addActionListener(parametere  -> login());
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // SIMPLE LOGIN CHECK
        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");

            // OPEN NEXT FORM (Dashboard)
            new DashboardForm().setVisible(true);
            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}

