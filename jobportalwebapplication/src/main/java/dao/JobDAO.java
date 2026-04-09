package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.Job;
import util.DBConnection;

public class JobDAO {
	
	// Add job (ADMIN)
	public boolean addJob(Job job) {
		String query = "insert into jobs(title,description,company,location,salary,admin_id) values(?,?,?,?,?,?)";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1,job.getTitle());
			ps.setString(2,job.getDescription());
			ps.setString(3,job.getCompany());
			ps.setString(4,job.getLocation());
			ps.setDouble(5,job.getSalary());
			ps.setInt(6, job.getAdminId());
			int result = ps.executeUpdate();
			
			return result>0;
			
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return false;
	}
	
	// view jobs (USER)
	
	public List<Job> getAllJobs(){
		
		String query = "SELECT * from jobs";
		
		List<Job> jobs = new ArrayList<Job>();
		
		try {
			Connection con = DBConnection.getConnection();
			Statement st = con.createStatement();
			
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				Job job = new Job();
				
				job.setJobId(rs.getInt(1));
				job.setTitle(rs.getString(2));
				job.setDescription(rs.getString(3));
				job.setCompany(rs.getString(4));
				job.setLocation(rs.getString(5));
				job.setSalary(rs.getDouble(6));
				
				jobs.add(job);
			}
		
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return jobs;
	}
}