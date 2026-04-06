import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FactServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();
        int n = Integer.parseInt(req.getParameter("num"));

        int fact = 1;
        for(int i=1;i<=n;i++){
            fact *= i;
        }

        out.println("Factorial = " + fact);
    }
}