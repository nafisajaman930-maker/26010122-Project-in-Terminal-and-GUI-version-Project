import javax.swing.*;

public class GUIPatient extends JFrame {

    public GUIPatient() {
        setTitle("Patient Registration");
        setSize(350, 280);
        setLayout(new java.awt.GridLayout(6, 2));

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField gender = new JTextField();
        JTextField phone = new JTextField();
        JTextField disease = new JTextField();

        add(new JLabel("Patient Name:"));
        add(name);
        add(new JLabel("Age:"));
        add(age);
        add(new JLabel("Gender:"));
        add(gender);
        add(new JLabel("Phone:"));
        add(phone);
        add(new JLabel("Disease:"));
        add(disease);

        JButton register = new JButton("Register");
        add(register);

        register.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Patient Registered Successfully!")
        );

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GUIPatient().setVisible(true);
    }
}
