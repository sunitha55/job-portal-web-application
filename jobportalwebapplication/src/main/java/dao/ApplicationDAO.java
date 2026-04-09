package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.Applicant;
import dto.Application;
import util.DBConnection;

public class ApplicationDAO {
	
	
	public boolean applyJob(int userId,int jobId) {
		String query = "insert into applications(user_id,job_id,apply_date) values(?,?,CURRENT_DATE())";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setInt(1, userId);
			ps.setInt(2, jobId);
			
			int result = ps.executeUpdate();
			return result>0;
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	// VIEW APPLIED JOBS (USER)
    public List<Application> getUserApplications(int userId) {

        List<Application> list = new ArrayList<>();

        String query = "SELECT * FROM applications WHERE user_id=?";

        try {
        	
        	Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application();

                app.setAppId(rs.getInt("app_id"));
                app.setUserId(rs.getInt("user_id"));
                app.setJobId(rs.getInt("job_id"));
                app.setApplyDate(rs.getDate("apply_date"));

                list.add(app);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<Applicant> getApplicantsByAdmin(int adminId) {

        List<Applicant> list = new ArrayList<>();

        String query = "SELECT u.name, u.email, j.title, a.apply_date " +
                       "FROM applications a " +
                       "JOIN users u ON a.user_id = u.id " +
                       "JOIN jobs j ON a.job_id = j.job_id " +
                       "WHERE j.admin_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, adminId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Applicant a = new Applicant();

                a.setName(rs.getString("name"));
                a.setEmail(rs.getString("email"));
                a.setJobTitle(rs.getString("title"));
                a.setApplyDate(rs.getDate("apply_date"));
                
                System.out.println(a);

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}