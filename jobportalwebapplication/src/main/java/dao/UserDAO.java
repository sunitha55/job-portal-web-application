package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dto.User;
import util.DBConnection;

public class UserDAO {
	
	public boolean registerUser(User user) {
		String query="insert into users(name,email,password,role) values(?,?,?,?)";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			
			int result = ps.executeUpdate();
			return result>0;
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public User loginUser(String email,String password) {
		String query = "SELECT * from users where email=? and password=?";
		
		User user=null;
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			
			
			if(rs.next()) {
				user = new User();
				
				user.setId(rs.getInt(1));
				user.setName(rs.getString(2));
				user.setEmail(rs.getString(3));
				user.setRole(rs.getString(5));
				
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return user;
	}
}