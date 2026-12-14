package moviebooking.exercise3;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/exercise3/SaveServlet")
public class SaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        Cookie userCookie = new Cookie("username", username);

        userCookie.setMaxAge(24 * 60 * 60);
        userCookie.setPath(request.getContextPath());

        response.addCookie(userCookie);

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h3>Name saved successfully</h3>");
        out.println("<a href='" + request.getContextPath()
                + "/exercise3/WelcomeServlet'>Continue</a>");
        out.println("</body></html>");
    }
}