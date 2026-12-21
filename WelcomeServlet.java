
package Exercise4.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Exercise4.dao.UserDAO;
import Exercise4.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username =
                (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Sports Meet</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#eaf2f8;}");
        out.println("table{border-collapse:collapse;width:90%;}");
        out.println("th,td{border:1px solid #aaa;padding:10px;}");
        out.println("th{background:#154360;color:white;}");
        out.println("</style>");

        out.println("</head><body>");

        out.println("<h2>Welcome, " + username + "!</h2>");

        out.println("<h3>Login Successful</h3>");

        out.println("<h3>Registered Athletes</h3>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("<th>Event</th>");
        out.println("<th>Category</th>");
        out.println("<th>House</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getEvent() + "</td>");
            out.println("<td>" + u.getCategory() + "</td>");
            out.println("<td>" + u.getHouse() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");

        out.println("Register No: 25ITDA25");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
