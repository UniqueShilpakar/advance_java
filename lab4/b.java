import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AddServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int a = Integer.parseInt(req.getParameter("n1"));
        int b = Integer.parseInt(req.getParameter("n2"));

        out.println("<h2>Sum = " + (a+b) + "</h2>");
    }
}

<form action="AddServlet" method="post">
    Enter A: <input type="text" name="n1"><br>
    Enter B: <input type="text" name="n2"><br>
    <input type="submit" value="Add">
</form>