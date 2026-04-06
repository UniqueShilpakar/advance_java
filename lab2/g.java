import javax.swing.*;


public class g {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JTextField t = new JTextField(15);
        JButton show = new JButton("Show");
        JButton hide = new JButton("Hide");

        show.addActionListener(e -> t.setVisible(true));
        hide.addActionListener(e -> t.setVisible(false));

        f.setLayout(new java.awt.FlowLayout());
        f.add(t); f.add(show); f.add(hide);

        f.setSize(300,200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}