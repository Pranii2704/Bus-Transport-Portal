package Controller;

import DAO.BusPassUserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "33";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        BusPassUserDAO dao = new BusPassUserDAO();

        if (dao.login(username, password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            response.sendRedirect("welcome");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html><html lang='en'><head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Login - Bus Transport Portal</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div class='auth-wrapper'><div class='card'>");
            out.println("<div class='brand-header'>");
            out.println("<span class='brand-pill'>BUS TRANSPORT PASS</span>");
            out.println("<h1>Portal Login</h1>");
            out.println("<p class='subtitle'>Sign in to view active bus passes and boarding schedules.</p>");
            out.println("</div>");
            out.println("<div class='alert-error'>Invalid username or password. Please try again.</div>");
            out.println("<form action='login' method='post' class='form-stack'>");
            out.println("<div class='form-group'><label for='username'>Username</label>");
            out.println("<input type='text' id='username' name='username' required placeholder='Enter your username'></div>");
            out.println("<div class='form-group'><label for='password'>Password</label>");
            out.println("<input type='password' id='password' name='password' required placeholder='Enter your password'></div>");
            out.println("<button type='submit' class='btn-primary'>Login</button>");
            out.println("</form>");
            out.println("<p class='switch-link'>New passenger? <a href='signup.html'>Create a Bus Pass</a></p>");
            out.println("<footer class='card-footer'>Student: " + REG_NO + "</footer>");
            out.println("<script src='js/script.js'></script>");
            out.println("</div></div></body></html>");
            out.println("</div></div></body></html>");
        }
    }
}