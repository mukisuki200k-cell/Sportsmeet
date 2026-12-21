
package Exercise4.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Exercise4.dao.UserDAO;
import Exercise4.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        User u = new User();

        u.setUsername(request.getParameter("username"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));
        u.setEvent(request.getParameter("event"));
        u.setCategory(request.getParameter("category"));
        u.setHouse(request.getParameter("house"));

        UserDAO dao = new UserDAO();

        out.println("<html><body>");
        out.println("<h2>Sports Meet Registration</h2>");

        if (dao.register(u)) {
            out.println("<h3>Sign-up successful!</h3>");
            out.println("<a href='login.html'>Login Now</a>");
        } else {
            out.println("<h3>Username already exists "
                    + "or database error</h3>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("Register No: 25ITDA25");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
