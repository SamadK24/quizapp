package com.quizapp.servlet;

import com.quizapp.model.User;
import com.quizapp.service.AuthService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {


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
    String email    = request.getParameter("email");

    User user = new User();
    user.setUserName(username);
    user.setPassword(password);   
    user.setEmail(email);
    user.setRole("USER");

    boolean created = authService.register(user);

    if (created) {
    
        response.sendRedirect(request.getContextPath() + "/Login.html?registered=1");
    } else {
        
        response.sendRedirect(request.getContextPath() + "/register.html?error=1");
    }
}
}
