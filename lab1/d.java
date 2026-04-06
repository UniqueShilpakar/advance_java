import javax.swing.*;
import java.awt.*;

public class d {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");
        f.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JButton b1 = new JButton("Button 1");
        gbc.gridx = 0;
        gbc.gridy = 0;
        f.add(b1, gbc);

        JButton b2 = new JButton("Button 2");
        gbc.gridx = 1;
        gbc.gridy = 0;
        f.add(b2, gbc);

        JButton b3 = new JButton("Button 3");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        f.add(b3, gbc);

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}