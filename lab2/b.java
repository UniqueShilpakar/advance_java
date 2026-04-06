import javax.swing.*;
import java.awt.*;


public class b {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JMenuBar mb = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenu help = new JMenu("Help");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");

        JMenuItem about = new JMenuItem("About Us");

        exit.addActionListener(e -> System.exit(0));

        about.addActionListener(e -> {
            JDialog d = new JDialog(f, "About Us", true);
            d.setLayout(new FlowLayout());

            JLabel name = new JLabel("unique_shilpakar");
            JLabel contact = new JLabel("Contact: 98XXXXXXXX");

            name.setFont(new Font("Algerian", Font.BOLD, 26));
            contact.setFont(new Font("Algerian", Font.BOLD, 26));

            d.add(name);
            d.add(contact);

            d.setSize(400, 200);
            d.setVisible(true);
        });

        file.add(newItem);
        file.add(save);
        file.add(open);
        file.add(exit);

        help.add(about);

        mb.add(file);
        mb.add(help);

        f.setJMenuBar(mb);

        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}