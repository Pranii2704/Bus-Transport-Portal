package Controller;

import DAO.BusPassUserDAO;
import model.BusPassUser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "YOUR_REGISTER_NUMBER";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String loggedInUser = (String) session.getAttribute("username");
        BusPassUserDAO dao = new BusPassUserDAO();
        List<BusPassUser> passHolders = dao.getAllUsers();

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String serverTime = LocalDateTime.now().format(dtf);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Dashboard - Bus Transport Portal</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head><body>");

        out.println("<div class='dashboard-wrapper'><div class='card dashboard-card'>");
        out.println("<div class='dashboard-topbar'>");
        out.println("<div>");
        out.println("<span class='brand-pill'>BUS TRANSPORT PASS</span>");
        out.println("<h1>Welcome, " + escapeHtml(loggedInUser) + "!</h1>");
        out.println("<p class='status-ok'>Login successful.</p>");
        out.println("</div>");
        out.println("<a href='logout' class='btn-logout'>Logout</a>");
        out.println("</div>");

        out.println("<div class='section-header'>");
        out.println("<h2>Registered Bus Pass Holders</h2>");
        out.println("<span class='count-badge'>" + passHolders.size() + " Active Passes</span>");
        out.println("</div>");

        out.println("<div class='table-container'><table>");
        out.println("<thead><tr>");
        out.println("<th>ID</th><th>Username</th><th>Email</th><th>Route</th>");
        out.println("<th>Stop</th><th>Boarding Time</th><th>Fee (₹)</th><th>Created</th>");
        out.println("</tr></thead><tbody>");

        for (BusPassUser u : passHolders) {
            String createdStr = (u.getCreatedAt() != null)
                    ? u.getCreatedAt().toLocalDateTime().format(dateFmt)
                    : "-";
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td><strong>" + escapeHtml(u.getUsername()) + "</strong></td>");
            out.println("<td>" + escapeHtml(u.getEmail()) + "</td>");
            out.println("<td><span class='route-tag'>" + escapeHtml(u.getRoute()) + "</span></td>");
            out.println("<td>" + escapeHtml(u.getStop()) + "</td>");
            out.println("<td>" + escapeHtml(u.getBoardingTime()) + "</td>");
            out.println("<td class='fee-cell'>₹" + String.format("%.2f", u.getFee()) + "</td>");
            out.println("<td>" + createdStr + "</td>");
            out.println("</tr>");
        }

        out.println("</tbody></table></div>");
        out.println("<footer class='card-footer'>Student: " + REG_NO + " &nbsp;|&nbsp; Server time: " + serverTime + "</footer>");
        out.println("</div></div></body></html>");
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
}
