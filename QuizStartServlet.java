package com.quizapp.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.quizapp.service.QuizService;
@WebServlet("/quiz/start")
public class QuizStartServlet  extends HttpServlet {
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

	    
	    List<Integer> questionIds = quizService.loadQuestionIds();
	    if (questionIds == null || questionIds.isEmpty()) {
	        response.setContentType("text/html;charset=UTF-8");
	        response.getWriter().write(
	            "<!DOCTYPE html><html><head><title>No Questions</title></head><body>" +
	            "<h2>No questions available.</h2>" +
	            "<p>Please contact the administrator.</p>" +
	            "</body></html>"
	        );
	        return;
	    }

	    
	    session.setAttribute(SessionKeys.QUESTION_IDS, questionIds);
	    session.setAttribute(SessionKeys.CURRENT_INDEX, 0);
	    Map<Integer, Integer> answersMap = new HashMap<>();
	    session.setAttribute(SessionKeys.ANSWERS_MAP, answersMap);

	    
	    response.sendRedirect(request.getContextPath() + "/quiz/question");
	}

}
