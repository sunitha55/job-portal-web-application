package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ApplicationDAO;
import dto.User;

@WebServlet("/applyJob")
public class ApplyJobServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		User user = (User)session.getAttribute("user");
		
		if(session==null || user==null) {
			resp.sendRedirect("login.jsp");
		}
		
		int userId = user.getId();
		int jobId = Integer.parseInt(req.getParameter("jobId"));
		
		ApplicationDAO applicationDAO = new ApplicationDAO();
		if(applicationDAO.applyJob(userId, jobId)) {
			resp.getWriter().println("Applied Successfully...");
		}else {
			resp.getWriter().println("Failed to Apply...");
		}
		
		
		

	}
}
