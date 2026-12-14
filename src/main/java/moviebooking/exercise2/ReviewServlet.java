package moviebooking.exercise2;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/exercise2/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String REGISTER_NUMBER =
            "ENTER_YOUR_REGISTER_NUMBER";

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("customerName") == null) {

            showExpired(request, response);
            return;
        }

        String story = request.getParameter("story");
        String acting = request.getParameter("acting");
        String music = request.getParameter("music");

        session.setAttribute("story", story);
        session.setAttribute("acting", acting);
        session.setAttribute("music", music);

        String customer =
                (String) session.getAttribute("customerName");

        String movie =
                (String) session.getAttribute("movieName");

        String sessionId = session.getId();

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Movie Feedback</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef2f6;padding:30px}");
        out.println(".card{width:500px;margin:auto;background:white;padding:20px;");
        out.println("border-radius:8px;box-shadow:0 2px 8px #ccc}");
        out.println("h3{color:#315879}");
        out.println("table{width:100%;border-collapse:collapse;font-size:13px}");
        out.println("th,td{border:1px solid #aaa;padding:5px;text-align:left}");
        out.println("th{background:#dce7f0;width:40%}");
        out.println("footer{font-size:10px;color:gray;border-top:1px solid #ddd;");
        out.println("margin-top:15px;padding-top:8px}");
        out.println("</style></head><body>");

        out.println("<div class='card'>");
        out.println("<h3>Your Movie Feedback</h3>");
        out.println("<table>");

        row(out, "Customer", customer);
        row(out, "Movie", movie);
        row(out, "Story", story);
        row(out, "Acting", acting);
        row(out, "Music", music);
        row(out, "Session ID", sessionId);

        out.println("</table>");

        out.println("<p><a href='" + request.getContextPath()
                + "/exercise2/ReviewServlet?logout=true'>Logout</a></p>");

        out.println("<footer>Student: " + REGISTER_NUMBER
                + " | Server time: " + new Date() + "</footer>");

        out.println("</div></body></html>");
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h3>You have logged out</h3>");
        out.println("<a href='" + request.getContextPath()
                + "/Step1.html'>Start Again</a>");
        out.println("<p>Student: " + REGISTER_NUMBER
                + " | Server time: " + new Date() + "</p>");
        out.println("</body></html>");
    }

    private void showExpired(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h3>Session expired – start again</h3>");
        out.println("<a href='" + request.getContextPath()
                + "/Step1.html'>Start Again</a>");
        out.println("<p>Student: " + REGISTER_NUMBER
                + " | Server time: " + new Date() + "</p>");
        out.println("</body></html>");
    }

    private void row(PrintWriter out, String field, String value) {
        out.println("<tr><th>" + field + "</th><td>"
                + value + "</td></tr>");
    }
}