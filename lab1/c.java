import javax.swing.*;
import java.awt.*;

public class c {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");
        f.setLayout(new GridLayout(2, 2));

        f.add(new JButton("1"));
        f.add(new JButton("2"));
        f.add(new JButton("3"));
        f.add(new JButton("4"));

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}