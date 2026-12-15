import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginWindow extends JFrame {
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JButton loginButton;

    public LoginWindow() {
        setTitle("Notebook - Login");
        setSize(360, 190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Username"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        panel.add(new JLabel(""));
        loginButton = new JButton("Login");
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        boolean validUsername = username.length() >= 5 && username.endsWith(".com");
        boolean validPassword = password.matches("\\d{6}");

        if (!validUsername && !validPassword) {
            JOptionPane.showMessageDialog(
                this,
                "Username must be at least 5 characters and end with .com, and password must be exactly 6 digits.",
                "Login Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!validUsername) {
            JOptionPane.showMessageDialog(
                this,
                "Username must contain at least 5 characters and end with .com (e.g., user@x.com).",
                "Invalid Username",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!validPassword) {
            JOptionPane.showMessageDialog(
                this,
                "Password must contain exactly 6 digits.",
                "Invalid Password",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        NotebookWindow notebookWindow = new NotebookWindow(new StorageManager("personal_notes.txt"));
        notebookWindow.setVisible(true);
        dispose();
    }
}