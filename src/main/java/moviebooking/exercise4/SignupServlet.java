package moviebooking.exercise4;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User(username, password, email);

        UserDAO dao = new UserDAO();

        try {
            boolean result = dao.register(user);

            if (result) {
                out.println("<h2>Registration Successful!</h2>");
                out.println("<a href='login.jsp'>Login Here</a>");
            } else {
                out.println("<h2>Username Already Exists!</h2>");
                out.println("<a href='signup.jsp'>Try Again</a>");
            }

        } catch (SQLException e) {
            out.println("<h2>Database Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }

        out.println("<hr>");
        out.println("<p>Register Number: YOUR_REGISTER_NUMBER</p>");
        out.println("<p>Server Time: " + new java.util.Date() + "</p>");
    }
}