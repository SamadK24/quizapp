package com.quizapp.dbConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.quizapp.model.User;

public class UserFunctions {

	public boolean addUser(User u) {
	    if (u == null ||
	        u.getUserName() == null || u.getUserName().trim().isEmpty() ||
	        u.getPassword() == null || u.getPassword().trim().isEmpty() ||
	        u.getEmail() == null || u.getEmail().trim().isEmpty()) {
	        return false;
	    }
	    
	    if(u.getPassword().length()<4) {
	    	System.out.println("Password length cannot be less than 4 digits");
	    	return false;
	    }
	    
	    if(!u.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
	    	return false;
	    }
	    
	    if(u.getRole()==null || u.getRole().trim().isEmpty()) {
	    	u.setRole("USER");
	    }
	    
	    if(usernameExists(u.getUserName())) {
	    	System.out.println("Username already exists");
	    	return false;
	    }
	    
	    String insertQuery="INSERT INTO users(username,password,email,role) VALUES (?,?,?,?)";
	    
	    try(Connection conn=DBConnection.getConnection();
	    		PreparedStatement stmt=conn.prepareStatement(insertQuery)){
	    	stmt.setString(1, u.getUserName());
	    	stmt.setString(2, u.getPassword());
	    	stmt.setString(3,u.getEmail());
	    	stmt.setString(4, u.getRole());
	    	
	    	int rows=stmt.executeUpdate();
	    	if(rows==1) {
	    		System.out.println("User added successfully");
	    		return true;
	    	}
	    	else {
	    		System.out.println("Error in adding users");
	    		return false;
	    	}
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    	return false;
	    }
	    
}
	
	private boolean usernameExists(String username) {
		System.out.println("Checking if username: "+username+" already exists in database");
		String query="SELECT COUNT(*) FROM users WHERE username=?";
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement stmt=conn.prepareStatement(query)){
			stmt.setString(1,username);
			
			ResultSet rs=stmt.executeQuery();
			if(rs.next()) {
				int count=rs.getInt(1);
				if(count>0) {
					System.out.println("Username: "+username+" already exists");
					return true;
				}else {
					System.out.println("Username: "+username+" is available");
					return false;
				}
			}
		}catch(SQLException e) {
			System.out.println("Error occured while checking username");
			e.printStackTrace();
		}
		return false;
	}
	
	public User validateUser(String username,String password) {
		 if(username==null || username.trim().isEmpty() ||
				 password==null || password.trim().isEmpty()) {
			 System.out.println("Invalid input");
			 return null;
		 }
		 
		 String query="SELECT id,username,email,role FROM users WHERE username=? AND password=?";
		 try(Connection conn=DBConnection.getConnection();
				 PreparedStatement stmt=conn.prepareStatement(query)){
			 
			 stmt.setString(1, username);
			 stmt.setString(2, password);
			 
			 try(ResultSet rs=stmt.executeQuery()){
				 if(rs.next()) {
					 User user=new User();
					 user.setUserId(rs.getInt("id"));
					 user.setUserName(rs.getString("username"));
	                    user.setEmail(rs.getString("email"));
	                    user.setRole(rs.getString("role"));
	                    return user;
					 
				 }else {
					 return null;
				 }
			 }
		 }catch(SQLException e) {
			 e.printStackTrace();
			 return null;
		 }
	}
}
