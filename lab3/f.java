import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class f {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");

        JTextField id = new JTextField(5);
        JTextField name = new JTextField(10);
        JTextField address = new JTextField(10);
        JTextField age = new JTextField(5);

        JButton btn = new JButton("Save");

        btn.addActionListener(e -> {
            try{
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bca","root","");

                PreparedStatement ps = con.prepareStatement(
                    "insert into student values(?,?,?,?)");

                ps.setInt(1,Integer.parseInt(id.getText()));
                ps.setString(2,name.getText());
                ps.setString(3,address.getText());
                ps.setInt(4,Integer.parseInt(age.getText()));

                ps.executeUpdate();
                JOptionPane.showMessageDialog(f,"Saved");

            }catch(Exception ex){
                System.out.println(ex);
            }
        });

        f.setLayout(new FlowLayout());
        f.add(new JLabel("ID")); f.add(id);
        f.add(new JLabel("Name")); f.add(name);
        f.add(new JLabel("Address")); f.add(address);
        f.add(new JLabel("Age")); f.add(age);
        f.add(btn);

        f.setSize(300,300);
        f.setVisible(true);
    }
}