import java.sql.*;

public class g {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bca","root","");

            PreparedStatement ps = con.prepareStatement(
                "select * from student where name=?");

            ps.setString(1,"unique shilpakar bca");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                System.out.println("Login Successful");
            } else {
                System.out.println("Invalid User");
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}