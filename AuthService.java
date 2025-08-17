package com.quizapp.service;

import com.quizapp.dbConn.UserFunctions;
import com.quizapp.model.User;

public class AuthService {

	
	private final UserFunctions userDao;
	
	public AuthService() {
		this.userDao= new UserFunctions();
	}
	
	public boolean register(User user) {
		
		return userDao.addUser(user);
	}
	
	public User login(String username,String password) {
		return userDao.validateUser(username, password);
	}
	
	public boolean isAdmin(User user) {
	    return user != null && "ADMIN".equalsIgnoreCase(user.getRole());
	}
	
	
}
