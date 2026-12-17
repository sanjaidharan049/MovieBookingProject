package moviebooking.exercise4;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
            return;
        }

        String username = (String) session.getAttribute("username");

        out.println("<html><body>");
        out.println("<h2>Welcome, " + username + "!</h2>");
        out.println("<h3>Registered Users</h3>");

        try {
            UserDAO dao = new UserDAO();
            List<User> users = dao.getAllUsers();

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Email</th>");
            out.println("</tr>");

            for (User user : users) {
                out.println("<tr>");
                out.println("<td>" + user.getId() + "</td>");
                out.println("<td>" + user.getUsername() + "</td>");
                out.println("<td>" + user.getEmail() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch (SQLException e) {
            out.println("<p>Database Error: "
                    + e.getMessage() + "</p>");
        }

        out.println("<hr>");
        out.println("<p>Register Number: YOUR_REGISTER_NUMBER</p>");
        out.println("<p>Server Time: "
                + new java.util.Date() + "</p>");

        out.println("</body></html>");
    }
}