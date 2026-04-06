import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ReverseServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();
        int num = Integer.parseInt(req.getParameter("num"));

        int rev = 0;
        while(num != 0){
            rev = rev * 10 + num % 10;
            num /= 10;
        }

        out.println("Reverse = " + rev);
    }
}

<form action="ReverseServlet" method="post">
    Enter Number: <input type="text" name="num">
    <input type="submit">
</form>