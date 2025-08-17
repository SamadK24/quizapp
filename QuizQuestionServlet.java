package com.quizapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.quizapp.model.Answer;
import com.quizapp.model.QuestionWithOptions;
import com.quizapp.service.QuizService;

@WebServlet("/quiz/question")
public class QuizQuestionServlet extends HttpServlet {
	private QuizService quizService;

	@Override
	public void init() throws ServletException {
	    this.quizService = new QuizService();
	}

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

	    if (currentIndex < 0 || currentIndex >= questionIds.size()) {
	        response.sendRedirect(request.getContextPath() + "/quiz/final");
	        return;
	    }

	    int questionId = questionIds.get(currentIndex);
	    QuestionWithOptions qwo = quizService.loadQuestionWithAnswers(questionId);
	    if (qwo == null) {
	        response.sendRedirect(request.getContextPath() + "/quiz/final");
	        return;
	    }

	    Map<Integer, Integer> answersMap =
	            (Map<Integer, Integer>) session.getAttribute(SessionKeys.ANSWERS_MAP);
	    Integer selectedAnswerId = (answersMap != null) ? answersMap.get(questionId) : null;
	    boolean showError = "1".equals(request.getParameter("error"));

	    boolean isFirst = currentIndex == 0;
	    boolean isLast = currentIndex == questionIds.size() - 1;

	    String ctx = request.getContextPath();

	    response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Question " + (currentIndex + 1) + "</title><link rel='stylesheet' href='" + ctx + "/css/styles.css'></head>");
	    out.println("<body>");
	    out.println("<div class='container'>");

	    out.println("<div class='quiz-header'>");
	    out.println("<h2 class='mt-0 mb-0'>Question</h2>");
	    out.println("<div class='quiz-progress'>Question " + (currentIndex + 1) + " of " + questionIds.size() + "</div>");
	    out.println("</div>");

	    if (showError) {
	        out.println("<div class='alert alert-error'>Please select an option before continuing.</div>");
	    }

	    out.println("<p class='quiz-question'>" + escape(qwo.getQuestion().getQuestionText()) + "</p>");

	    out.println("<form action='" + ctx + "/quiz/answer' method='post'>");
	    out.println("<div class='quiz-options'>");
	    for (Answer a : qwo.getAnswers()) {
	        boolean checked = (selectedAnswerId != null && selectedAnswerId == a.getId());
	        out.println("<label class='option'>");
	        out.println("<input type='radio' name='answerId' value='" + a.getId() + "'" + (checked ? " checked" : "") + ">");
	        out.println(" " + escape(a.getAnswerText()));
	        out.println("</label>");
	    }
	    out.println("</div>");

	    out.println("<div class='quiz-actions actions'>");

	    if (!isFirst) {
	        out.println("<a class='btn btn-secondary' href='" + ctx + "/quiz/back'>Back</a>");
	        out.println("&nbsp;&nbsp;");
	    }

	    if (!isLast) {
	        out.println("<input class='btn' type='submit' value='Next'>");
	    } else {
	        out.println("<input class='btn' type='submit' value='Submit'>");
	    }

	    out.println("</div>");
	    out.println("</form>");

	    out.println("</div>");
	    out.println("</body></html>");
	}

	private String escape(String s) {
	    if (s == null) return "";
	    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}




}
