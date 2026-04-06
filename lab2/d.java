import javax.swing.*;

public class d {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");
        f.setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(20,20,100,30);
        JTextField t1 = new JTextField();
        t1.setBounds(120,20,150,30);

        JComboBox cb = new JComboBox(new String[]{"BCA","BBS","BIM"});
        cb.setBounds(120,60,150,30);

        JRadioButton m = new JRadioButton("Male");
        JRadioButton fe = new JRadioButton("Female");
        m.setBounds(120,100,70,30);
        fe.setBounds(200,100,80,30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(m); bg.add(fe);

        JCheckBox c1 = new JCheckBox("Music");
        JCheckBox c2 = new JCheckBox("Dance");
        JCheckBox c3 = new JCheckBox("Sports");
        c1.setBounds(120,140,80,30);
        c2.setBounds(200,140,80,30);
        c3.setBounds(280,140,80,30);

        JList list = new JList(new String[]{"Java","C","Python"});
        list.setBounds(120,180,100,60);

        JButton submit = new JButton("Submit");
        submit.setBounds(120,260,100,30);

        f.add(l1); f.add(t1); f.add(cb);
        f.add(m); f.add(fe);
        f.add(c1); f.add(c2); f.add(c3);
        f.add(list); f.add(submit);

        f.setSize(400,350);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}