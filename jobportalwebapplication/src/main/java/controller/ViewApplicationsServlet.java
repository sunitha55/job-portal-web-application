package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ApplicationDAO;
import dto.Application;
import dto.User;

@WebServlet("/myApplications")
public class ViewApplicationsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        
        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        
        
        ApplicationDAO dao = new ApplicationDAO();
        List<Application> list = dao.getUserApplications(user.getId());
        

        req.setAttribute("applications", list);
        RequestDispatcher rd = req.getRequestDispatcher("my_applications.jsp");
        rd.forward(req, resp);
    }
}