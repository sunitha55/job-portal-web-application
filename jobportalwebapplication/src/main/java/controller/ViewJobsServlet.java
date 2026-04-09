package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.JobDAO;
import dto.Job;

@WebServlet("/viewJobs")
public class ViewJobsServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		JobDAO jobDAO = new JobDAO();
		List<Job> jobs = jobDAO.getAllJobs();
		
		req.setAttribute("jobs", jobs);
		RequestDispatcher rd = req.getRequestDispatcher("view_jobs.jsp");
		rd.forward(req, resp);
		
		
	}
}