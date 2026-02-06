import javax.swing.*;
public class LoginFrame extends JFrame{
    public LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField(15);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(15);
        JButton loginBtn = new JButton("Login");

        loginBtn.addActionListener(e -> {
            // Dummy check
            if (userText.getText().equals("admin") && new String(passText.getPassword()).equals("1234")) {
                new DashboardFrame(); // Next screen
                dispose(); // Close login frame
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        });

        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);
        panel.add(loginBtn);

        add(panel);
        setVisible(true);
        }
}


