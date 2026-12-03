import javax.swing.*;

public class GUILogin extends JFrame {

    public GUILogin() {
        setTitle("Hospital Login");

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton btn = new JButton("Login");

        setLayout(new java.awt.GridLayout(4, 2));

        add(new JLabel("Username:"));
        add(user);
        add(new JLabel("Password:"));
        add(pass);
        add(new JLabel(""));
        add(btn);

        btn.addActionListener(e -> {
            if (user.getText().equals("admin") &&
                new String(pass.getPassword()).equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }
        });

        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GUILogin().setVisible(true);
    }
}