package moviebooking.exercise4;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        try {
            boolean result = dao.login(username, password);

            if (result) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);

                response.sendRedirect(
                    request.getContextPath() + "/welcome");
            } else {
                PrintWriter out = response.getWriter();

                out.println("<h2>Invalid Username or Password!</h2>");
                out.println("<a href='login.jsp'>Try Again</a>");
            }

        } catch (SQLException e) {
            PrintWriter out = response.getWriter();

            out.println("<h2>Database Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}