package com.quizapp.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.quizapp.service.QuizService;

@WebServlet("/quiz/answer")
public class QuizAnswerServlet extends HttpServlet {
	private QuizService quizService;

	@Override
	public void init() throws ServletException {
	    this.quizService = new QuizService();
	}

	@Override
	@SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    if (session == null || session.getAttribute(SessionKeys.USER_ID) == null) {
	        response.sendRedirect(request.getContextPath() + "/Login.html");
	        return;
	    }

	    List<Integer> questionIds = (List<Integer>) session.getAttribute(SessionKeys.QUESTION_IDS);
	    Integer currentIndex = (Integer) session.getAttribute(SessionKeys.CURRENT_INDEX);
	    Map<Integer, Integer> answersMap = (Map<Integer, Integer>) session.getAttribute(SessionKeys.ANSWERS_MAP);

	    if (questionIds == null || currentIndex == null || answersMap == null) {
	        response.sendRedirect(request.getContextPath() + "/quiz/start");
	        return;
	    }

	    if (currentIndex < 0 || currentIndex >= questionIds.size()) {
	        response.sendRedirect(request.getContextPath() + "/quiz/final");
	        return;
	    }

	    String answerIdStr = request.getParameter("answerId");
	    if (answerIdStr == null || answerIdStr.trim().isEmpty()) {
	        response.sendRedirect(request.getContextPath() + "/quiz/question?error=1");
	        return;
	    }

	    int selectedAnswerId;
	    try {
	        selectedAnswerId = Integer.parseInt(answerIdStr);
	    } catch (NumberFormatException e) {
	        response.sendRedirect(request.getContextPath() + "/quiz/question?error=1");
	        return;
	    }

	    int questionId = questionIds.get(currentIndex);

	   
	    if (!quizService.answerBelongsToQuestion(selectedAnswerId, questionId)) {
	        response.sendRedirect(request.getContextPath() + "/quiz/question?error=1");
	        return;
	    }

	    answersMap.put(questionId, selectedAnswerId);

	    currentIndex = currentIndex + 1;
	    session.setAttribute(SessionKeys.CURRENT_INDEX, currentIndex);

	    if (currentIndex < questionIds.size()) {
	        response.sendRedirect(request.getContextPath() + "/quiz/question");
	    } else {
	        response.sendRedirect(request.getContextPath() + "/quiz/final");
	    }
	}

}
