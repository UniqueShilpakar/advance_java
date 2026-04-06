import java.sql.*;

public class b {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bca","root","");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from student");

            while(rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("address") + " " +
                    rs.getInt("age")
                );
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}