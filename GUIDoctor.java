import javax.swing.*;

public class GUIDoctor extends JFrame {

    public GUIDoctor() {
        setTitle("Doctor Information");
        setSize(300, 200);
        setLayout(new java.awt.GridLayout(4, 1));

        add(new JLabel("Doctor: Dr.Rakib"));
        add(new JLabel("Department: Medicine"));
        add(new JLabel("Fee: 700 BDT"));

        JButton back = new JButton("Back");
        add(back);

        back.addActionListener(e -> dispose());

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        new GUIDoctor().setVisible(true);
    }
}