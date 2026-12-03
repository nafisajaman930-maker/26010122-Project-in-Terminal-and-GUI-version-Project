import javax.swing.*;

public class GUIBill extends JFrame {

    public GUIBill() {
        setTitle("Bill Calculation");
        setSize(350, 250);
        setLayout(new java.awt.GridLayout(4, 2));

        JTextField doctor = new JTextField("700");
        JTextField room = new JTextField();
        JTextField medicine = new JTextField();

        add(new JLabel("Doctor Fee:"));
        add(doctor);

        add(new JLabel("Room Charge:"));
        add(room);
        add(new JLabel("Medicine Fee:"));
        add(medicine);

        JButton btn = new JButton("Calculate");
        add(btn);

        btn.addActionListener(e -> {
            int total = Integer.parseInt(doctor.getText())
                      + Integer.parseInt(room.getText())
                      + Integer.parseInt(medicine.getText());

            JOptionPane.showMessageDialog(this,
                "Total Bill: " + total + " BDT");
        });

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GUIBill().setVisible(true);
    }
}
