import javax.swing.*;
import java.sql.*;

public class e {
    public static void main(String[] args) {
        JFrame f = new JFrame("unique_shilpakar");
        JButton btn = new JButton("Delete");

        btn.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                f, "Delete record?", "Confirm",
                JOptionPane.YES_NO_OPTION);

            if(result == JOptionPane.YES_OPTION){
                try{
                    Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/bca","root","");

                    PreparedStatement ps = con.prepareStatement(
                        "delete from student where id=?");

                    ps.setInt(1,1);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(f,"Deleted");
                }catch(Exception ex){
                    System.out.println(ex);
                }
            }
        });

        f.add(btn);
        f.setSize(200,200);
        f.setVisible(true);
    }
}