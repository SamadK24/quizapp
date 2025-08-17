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
import com.quizapp.model.Question;
import com.quizapp.model.ResultDetail;
import com.quizapp.service.QuizService;

@WebServlet("/quiz/final")
public class QuizFinalServlet extends HttpServlet {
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

	    String rid = request.getParameter("resultId");
	    int resultId;
	    try {
	        resultId = Integer.parseInt(rid);
	    } catch (Exception e) {
	        response.sendRedirect(request.getContextPath() + "/dashboard");
	        return;
	    }

	    List<ResultDetail> details = quizService.listResultDetails(resultId);

	    String ctx = request.getContextPath();

	    response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Result Details</title><link rel='stylesheet' href='" + ctx + "/css/styles.css'></head>");
	    out.println("<body>");
	    out.println("<div class='container'>");

	    out.println("<h2>Result Details</h2>");
	    out.println("<div class='actions mb-12'><a class='btn btn-outline' href='" + ctx + "/dashboard'>Back to Dashboard</a></div>");

	    if (details == null || details.isEmpty()) {
	        out.println("<p>No details found for this attempt.</p>");
	        out.println("</div></body></html>");
	        return;
	    }

	    out.println("<ol>");
	    for (ResultDetail d : details) {
	        Question q = quizService.getQuestionById(d.getQuestionId());
	        out.println("<li>");
	        out.println("<p><strong>Question:</strong> " + escape(q != null ? q.getQuestionText() : "(deleted)") + "</p>");

	        Answer selected = null;
	        if (d.getSelectedAnswerId() != null) {
	            selected = quizService.getAnswerById(d.getSelectedAnswerId());
	        }

	        var qwo = quizService.loadQuestionWithAnswers(d.getQuestionId());
	        String correctText = "(unknown)";
	        if (qwo != null) {
	            for (Answer a : qwo.getAnswers()) {
	                if (a.isCorrect()) { correctText = a.getAnswerText(); break; }
	            }
	        }

	        String selectedText = (selected != null) ? selected.getAnswerText() : "(no selection)";
	        out.println("<p><strong>Selected:</strong> " + escape(selectedText) + (d.isCorrect() ? " <span class='correct'>(Correct)</span>" : " <span class='incorrect'>(Incorrect)</span>") + "</p>");
	        if (!d.isCorrect()) {
	            out.println("<p><strong>Correct:</strong> " + escape(correctText) + "</p>");
	        }
	        out.println("</li>");
	    }
	    out.println("</ol>");

	    out.println("</div>");
	    out.println("</body></html>");
	}

	private String escape(String s) {
	    if (s == null) return "";
	    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}



}
