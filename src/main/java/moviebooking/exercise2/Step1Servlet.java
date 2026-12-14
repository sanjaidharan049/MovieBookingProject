package moviebooking.exercise2;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/exercise2/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();

        String customerName =
                request.getParameter("customerName");

        String movieName =
                request.getParameter("movieName");

        session.setAttribute("customerName", customerName);
        session.setAttribute("movieName", movieName);

        RequestDispatcher rd =
                request.getRequestDispatcher("/rate.html");

        rd.forward(request, response);
    }
}