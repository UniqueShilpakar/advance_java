import javax.swing.*;


public class f {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JTextField t = new JTextField(5);
        JTextArea area = new JTextArea(10,20);
        JButton btn = new JButton("Show Table");

        btn.addActionListener(e -> {
            int n = Integer.parseInt(t.getText());
            area.setText("");
            for(int i=1;i<=10;i++){
                area.append(n + " x " + i + " = " + (n*i) + "\n");
            }
        });

        f.setLayout(new java.awt.FlowLayout());
        f.add(t); f.add(btn); f.add(area);

        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}