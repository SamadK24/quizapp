package com.quizapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    if (session == null || session.getAttribute(SessionKeys.USER_ID) == null) {
	        response.sendRedirect(request.getContextPath() + "/Login.html");
	        return;
	    }

	    String username = null;
	    Object u = session.getAttribute(SessionKeys.USERNAME);
	    if (u instanceof String) username = (String) u;

	    String ctx = request.getContextPath();

	    response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Home</title><link rel='stylesheet' href='" + ctx + "/css/styles.css'></head>");
	    out.println("<body>");
	    out.println("<div class='container'>");

	    out.println("<h2>Welcome</h2>");
	    if (username != null) {
	        out.println("<p>Hello, " + escape(username) + "!</p>");
	    }

	    out.println("<form action='" + ctx + "/quiz/start' method='get' style='display:inline;'>");
	    out.println("<button class='btn' type='submit'>Start Quiz</button>");
	    out.println("</form>");

	    out.println("&nbsp;&nbsp;");
	    out.println("<a class='btn' href='" + ctx + "/dashboard'>Dashboard</a>");
	    out.println("&nbsp;&nbsp;");
	    out.println("<a class='btn btn-secondary' href='" + ctx + "/logout'>Logout</a>");

	    out.println("</div>");
	    out.println("</body></html>");
	}

	private String escape(String s) {
	    if (s == null) return "";
	    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}


}
