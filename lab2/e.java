import javax.swing.*;


public class e {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JTextField t = new JTextField(15);
        JToggleButton btn = new JToggleButton("Toggle");

        btn.addItemListener(e -> {
            if (btn.isSelected()) {
                t.setText("Button is ON");
            } else {
                t.setText("Button is OFF");
            }
        });

        f.setLayout(new java.awt.FlowLayout());
        f.add(t);
        f.add(btn);

        f.setSize(300,200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}