import java.sql.*;

public class d {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bca","root","");

            PreparedStatement ps = con.prepareStatement(
                "delete from student where id=?");

            ps.setInt(1,1);

            ps.executeUpdate();

            System.out.println("Record Deleted Successfully");

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}