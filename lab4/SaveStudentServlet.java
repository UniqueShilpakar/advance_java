import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class SaveStudentServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();

        try{
            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bca","root","");

            PreparedStatement ps = con.prepareStatement(
            "insert into student values(?,?,?,?)");

            ps.setInt(1,Integer.parseInt(req.getParameter("id")));
            ps.setString(2,req.getParameter("name"));
            ps.setString(3,req.getParameter("address"));
            ps.setString(4,req.getParameter("faculty"));

            ps.executeUpdate();

            out.println("Data Saved Successfully");

        }catch(Exception e){
            out.println(e);
        }
    }
}