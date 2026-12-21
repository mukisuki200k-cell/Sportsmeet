
package Exercise4.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Exercise4.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h2>Sports Meet Login</h2>");

            out.println("<h3 style='color:red'>");
            out.println("Invalid username or password");
            out.println("</h3>");

            out.println("<a href='login.html'>Try Login Again</a>");

            out.println("<hr>");
            out.println("Register No: 25ITDA25");
            out.println("<br>Server Time: " + new Date());

            out.println("</body></html>");
        }
    }
}
