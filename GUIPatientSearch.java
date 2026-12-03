import javax.swing.*;

public class GUIPatientSearch extends JFrame {

    public GUIPatientSearch() {
        setTitle("Patient Search");
        setSize(350, 250);
        setLayout(new java.awt.GridLayout(5, 2));

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField disease = new JTextField();
        JTextField phone = new JTextField();

        add(new JLabel("Patient Name:"));
        add(name);
        add(new JLabel("Age:"));
        add(age);
        add(new JLabel("Disease:"));
        add(disease);
        add(new JLabel("Phone Number:"));
        add(phone);

        JButton search = new JButton("Search");
        add(search);

        search.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Patient: " + name.getText() +
                "\nAge: " + age.getText() +
                "\nDisease: " + disease.getText() +
                "\nPhone: " + phone.getText())
        );

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GUIPatientSearch().setVisible(true);
    }
}