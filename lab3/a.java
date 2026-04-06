import java.sql.*;

public class a {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bca","root","");

        PreparedStatement ps = con.prepareStatement(
            "insert into student values(?,?,?,?)");

        ps.setInt(1,1);
        ps.setString(2,"Ram");
        ps.setString(3,"Kathmandu");
        ps.setInt(4,20);

        ps.executeUpdate();
        System.out.println("Inserted");

        con.close();
    }
}