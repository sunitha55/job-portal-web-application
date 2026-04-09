package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ApplicationDAO;
import dto.Applicant;
import dto.User;

@WebServlet("/view_applicants")
public class ViewApplicantsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        
        if(user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int adminId = user.getId();

        ApplicationDAO dao = new ApplicationDAO();
        List<Applicant> list = dao.getApplicantsByAdmin(adminId);

        req.setAttribute("applicants", list);
        req.getRequestDispatcher("view_applicants.jsp").forward(req, resp);
    }
}