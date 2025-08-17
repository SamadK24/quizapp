package com.quizapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.quizapp.model.ResultAttempt;
import com.quizapp.service.QuizService;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
	private QuizService quizService;
	@Override
	public void init() throws ServletException {
	    this.quizService = new QuizService();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    if (session == null || session.getAttribute(SessionKeys.USER_ID) == null) {
	        response.sendRedirect(request.getContextPath() + "/Login.html");
	        return;
	    }

	    Integer userId = (Integer) session.getAttribute(SessionKeys.USER_ID);
	    String username = null;
	    Object u = session.getAttribute(SessionKeys.USERNAME);
	    if (u instanceof String) {
	        username = (String) u;
	    }

	    List<ResultAttempt> attempts = quizService.listResultsByUser(userId);

	    String ctx = request.getContextPath();

	    response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Dashboard</title><link rel='stylesheet' href='" + ctx + "/css/styles.css'></head>");
	    out.println("<body>");
	    out.println("<div class='container'>");

	    out.println("<h2>Dashboard</h2>");
	    if (username != null) {
	        out.println("<p>User: " + escape(username) + "</p>");
	    } else {
	        out.println("<p>User ID: " + userId + "</p>");
	    }

	    out.println("<div class='actions mb-12'>");
	    out.println("<a class='btn' href='" + ctx + "/quiz/start'>Retest</a>");
	    out.println("&nbsp;&nbsp;");
	    out.println("<a class='btn btn-secondary' href='" + ctx + "/logout'>Logout</a>");
	    out.println("</div>");

	    if (attempts == null || attempts.isEmpty()) {
	        out.println("<p>No attempts yet.</p>");
	    } else {
	        out.println("<table>");
	        out.println("<thead><tr><th>#</th><th>Score</th><th>Total</th><th>Date</th><th>Action</th></tr></thead>");
	        out.println("<tbody>");
	        int i = 1;
	        for (ResultAttempt a : attempts) {
	            out.println("<tr>");
	            out.println("<td>" + (i++) + "</td>");
	            out.println("<td>" + a.getScore() + "</td>");
	            out.println("<td>" + a.getTotal() + "</td>");
	            out.println("<td>" + a.getCreatedAt() + "</td>");
	            out.println("<td><a class='btn btn-outline' href='" + ctx + "/result?resultId=" + a.getId() + "'>See Result</a></td>");
	            out.println("</tr>");
	        }
	        out.println("</tbody>");
	        out.println("</table>");
	    }

	    out.println("</div>");
	    out.println("</body></html>");
	}

	private String escape(String s) {
	    if (s == null) return "";
	    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}



}
