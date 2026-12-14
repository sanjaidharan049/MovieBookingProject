package moviebooking.exercise3;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/exercise3/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String REGISTER_NUMBER =
            "ENTER_YOUR_REGISTER_NUMBER";

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = null;
        int visits = 0;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    visits = Integer.parseInt(c.getValue());
                }
            }
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        if (username == null) {

            out.println("<html><body>");
            out.println("<h3>Hello, Guest!</h3>");
            out.println("<a href='" + request.getContextPath()
                    + "/name.html'>Enter Your Name</a>");
            out.println("<p>Student: " + REGISTER_NUMBER
                    + " | Server time: " + new Date() + "</p>");
            out.println("</body></html>");

            return;
        }

        visits++;

        Cookie visitCookie =
                new Cookie("visits", String.valueOf(visits));

        visitCookie.setMaxAge(24 * 60 * 60);
        visitCookie.setPath(request.getContextPath());

        response.addCookie(visitCookie);

        out.println("<html><head><title>Welcome Back</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef2f6;padding:30px}");
        out.println(".card{width:500px;margin:auto;background:white;padding:20px;");
        out.println("border-radius:8px;box-shadow:0 2px 8px #ccc}");
        out.println("h3{color:#315879}");
        out.println("footer{font-size:10px;color:gray;border-top:1px solid #ddd;");
        out.println("margin-top:15px;padding-top:8px}");
        out.println("</style></head><body>");

        out.println("<div class='card'>");
        out.println("<h3>Welcome back, " + username + "!</h3>");

        out.println("<p>You have visited this page "
                + visits + " times.</p>");

        out.println("<footer>Student: " + REGISTER_NUMBER
                + " | Server time: " + new Date() + "</footer>");

        out.println("</div></body></html>");
    }
}