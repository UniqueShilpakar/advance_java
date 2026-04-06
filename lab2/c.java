import javax.swing.*;
import java.awt.*;


public class c {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");
        f.setLayout(new FlowLayout());

        JTextField name = new JTextField(10);
        JTextField contact = new JTextField(10);
        JButton btn = new JButton("Validate");

        btn.addActionListener(e -> {
            String n = name.getText();
            String c = contact.getText();

            if (!n.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(f, "Name should not contain numbers");
            } else if (!c.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(f, "Contact should not contain alphabets");
            } else {
                JOptionPane.showMessageDialog(f, "Valid Input");
            }
        });

        f.add(new JLabel("Name:"));
        f.add(name);
        f.add(new JLabel("Contact:"));
        f.add(contact);
        f.add(btn);

        f.setSize(300,200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
