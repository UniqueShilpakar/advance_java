import javax.swing.*;

public class e {
    public static void main(String[] args) {
        JFrame frame = new JFrame("unique_shilpakar");
        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");

        GroupLayout layout = new GroupLayout(frame.getContentPane());
        frame.getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addComponent(b1)
                .addComponent(b2)
        );

        layout.setVerticalGroup(
            layout.createParallelGroup()
                .addComponent(b1)
                .addComponent(b2)
        );

        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}