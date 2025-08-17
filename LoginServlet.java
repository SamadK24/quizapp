package com.quizapp.servlet;

import com.quizapp.model.User;
import com.quizapp.service.AuthService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {


private AuthService authService;

@Override
public void init() throws ServletException {
    this.authService = new AuthService();
}

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

	String username = request.getParameter("username");
	String password = request.getParameter("password");

	User user = authService.login(username, password);

	if (user != null) {
	    HttpSession session = request.getSession(true);
	    session.setAttribute(SessionKeys.USER_ID, user.getUserId());    
	    session.setAttribute(SessionKeys.USERNAME, user.getUserName());  
	    session.setAttribute("role", user.getRole());                    

	   
	    response.sendRedirect(request.getContextPath() + "/home");
	} else {

	    response.sendRedirect(request.getContextPath() + "/Login.html?error=1");
	}

}
}
