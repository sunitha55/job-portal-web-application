package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;
import dto.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		UserDAO userDAO = new UserDAO();
		User user = userDAO.loginUser(email, password);
		
		if(user!=null) {
			
			HttpSession session = req.getSession();
			session.setAttribute("user", user);
			session.setAttribute("role", user.getRole());
			
			if(user.getRole().equals("ADMIN")) {
				resp.sendRedirect("admin_dashboard.jsp");
			}else if(user.getRole().equals("USER")) {
				resp.sendRedirect("user_dashboard.jsp");
			}
		}else {
			resp.getWriter().println("not ..");
			System.out.println("Login failed");
		}
		
	}
	
}