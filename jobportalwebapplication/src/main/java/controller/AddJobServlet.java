package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.JobDAO;
import dto.Job;
import dto.User;

@WebServlet("/addJob")
public class AddJobServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		
		User user = (User) session.getAttribute("user");
		
		if(session==null || !session.getAttribute("role").equals("ADMIN")) {
			resp.sendRedirect("login.jsp");
			return;
		}
		String title = req.getParameter("title");
		String description = req.getParameter("description");
		String company = req.getParameter("company");
		String location = req.getParameter("location");
		double salary = Double.parseDouble(req.getParameter("salary"));
		
		Job job = new Job();
		job.setTitle(title);
		job.setDescription(description);
		job.setCompany(company);
		job.setLocation(location);
		job.setSalary(salary);
		
		int adminId = user.getId();  
		job.setAdminId(adminId);
		
		JobDAO jobDAO = new JobDAO();
		
		if(jobDAO.addJob(job)) {
			resp.getWriter().println("Job Added Successfulyy....");
		}else {
			resp.getWriter().println("Failed to Add Job");
		}
		
	}
}