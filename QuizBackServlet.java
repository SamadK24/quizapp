package com.quizapp.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/quiz/back")
public class QuizBackServlet extends HttpServlet {
	@Override
	@SuppressWarnings("unchecked")
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    if (session == null || session.getAttribute(SessionKeys.USER_ID) == null) {
	        response.sendRedirect(request.getContextPath() + "/Login.html");
	        return;
	    }

	    List<Integer> questionIds = (List<Integer>) session.getAttribute(SessionKeys.QUESTION_IDS);
	    Integer currentIndex = (Integer) session.getAttribute(SessionKeys.CURRENT_INDEX);

	    if (questionIds == null || currentIndex == null) {
	        response.sendRedirect(request.getContextPath() + "/quiz/start");
	        return;
	    }

	    if (currentIndex > 0) {
	        session.setAttribute(SessionKeys.CURRENT_INDEX, currentIndex - 1);
	    }

	    response.sendRedirect(request.getContextPath() + "/quiz/question");
	}

}
