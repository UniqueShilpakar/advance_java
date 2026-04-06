import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CookieServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();

        Cookie c1 = new Cookie("name","unique_shilpakar");
        res.addCookie(c1);

        Cookie[] cookies = req.getCookies();

        for(Cookie c : cookies){
            out.println(c.getName() + " = " + c.getValue() + "<br>");
        }
    }
}