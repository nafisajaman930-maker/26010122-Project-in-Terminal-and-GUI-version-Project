import javax.swing.*;

public class GUIAppointment extends JFrame {

    public GUIAppointment() {
        setTitle("Appointment Booking");
        setSize(350, 250);
        setLayout(new java.awt.GridLayout(5, 2));

        JTextField name = new JTextField();
        JTextField doctor = new JTextField();
        JTextField date = new JTextField();
        JTextField time = new JTextField();

        add(new JLabel("Patient Name:"));
        add(name);
        add(new JLabel("Doctor Name:"));
        add(doctor);
        add(new JLabel("Date:"));
        add(date);
        add(new JLabel("Time:"));
        add(time);

        JButton book = new JButton("Book");
        add(book);

        book.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Appointment Booked Successfully!")
        );

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GUIAppointment().setVisible(true);
    }
}