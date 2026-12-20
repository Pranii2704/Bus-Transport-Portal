package Controller;

import DAO.BusPassUserDAO;
import model.BusPassUser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "33";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username").trim();
        String password = request.getParameter("password");
        String email = request.getParameter("email").trim();
        String route = request.getParameter("route").trim();
        String stop = request.getParameter("stop").trim();
        String boardingTime = request.getParameter("boardingTime").trim();
        double fee = 0.0;

        try {
            fee = Double.parseDouble(request.getParameter("fee").trim());
        } catch (NumberFormatException e) {
            fee = 0.0;
        }

        BusPassUser user = new BusPassUser();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setRoute(route);
        user.setStop(stop);
        user.setBoardingTime(boardingTime);
        user.setFee(fee);

        BusPassUserDAO dao = new BusPassUserDAO();
        boolean created = dao.register(user);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Bus Pass Registration</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head><body>");
        out.println("<div class='auth-wrapper'><div class='card status-card'>");

        if (created) {
            out.println("<div class='badge-icon success-icon'>&#10003;</div>");
            out.println("<h1>Sign-up successful</h1>");
            out.println("<p class='subtitle'>Your Bus Transport pass account has been registered. You can log in now.</p>");
            out.println("<a href='login.html' class='btn-primary'>Proceed to Login</a>");
        } else {
            out.println("<div class='badge-icon error-icon'>&#10005;</div>");
            out.println("<h1>Username already exists</h1>");
            out.println("<p class='subtitle'>That username is already taken or registration failed. Please try a different username.</p>");
            out.println("<a href='signup.html' class='btn-primary'>Back to Sign Up</a>");
        }

        out.println("<footer class='card-footer'>Student: " + REG_NO + "</footer>");
        out.println("</div></div></body></html>");
    }
}