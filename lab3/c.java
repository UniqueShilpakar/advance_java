import java.sql.*;

public class c {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bca","root","");

            PreparedStatement ps = con.prepareStatement(
                "update student set age=? where id=?");

            ps.setInt(1,25);
            ps.setInt(2,1);

            ps.executeUpdate();

            System.out.println("Record Updated Successfully");

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}