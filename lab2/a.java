import javax.swing.*;
import java.awt.*;


public class a {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JTextField t1 = new JTextField(5);
        JTextField t2 = new JTextField(5);
        JTextField t3 = new JTextField(5);
        t3.setEditable(false);

        JButton add = new JButton("Add");
        JButton mul = new JButton("Multiply");

        add.addActionListener(e -> {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            t3.setText(String.valueOf(a + b));
        });

        mul.addActionListener(e -> {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            t3.setText(String.valueOf(a * b));
        });

        f.setLayout(new FlowLayout());
        f.add(t1); f.add(t2); f.add(t3);
        f.add(add); f.add(mul);

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}