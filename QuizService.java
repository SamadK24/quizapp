package com.quizapp.service;

import java.util.List;

import com.quizapp.dbConn.AFunctions;
import com.quizapp.dbConn.QFunctions;
import com.quizapp.dbConn.ResultFunctions;
import com.quizapp.model.Answer;
import com.quizapp.model.Question;
import com.quizapp.model.QuestionWithOptions;
import com.quizapp.model.ResultAttempt;
import com.quizapp.model.ResultDetail;

public class QuizService {
	private final QFunctions questionDao;
	private final AFunctions answerDao;
	private final ResultFunctions resultsDao;

	public QuizService() {
	    this.questionDao = new QFunctions();
	    this.answerDao = new AFunctions();
	    this.resultsDao = new ResultFunctions();
	}

	// Existing methods
	public List<Integer> loadQuestionIds() {
	    return questionDao.getAllQuestionIds();
	}

	public QuestionWithOptions loadQuestionWithAnswers(int questionId) {
	    Question question = questionDao.getQuestionById(questionId);
	    List<Answer> answers = answerDao.getAnswersByQuestionId(questionId);
	    if (question == null || answers == null || answers.isEmpty()) {
	        return null;
	    }
	    QuestionWithOptions qwo = new QuestionWithOptions();
	    qwo.setQuestion(question);
	    qwo.setAnswers(answers);
	    return qwo;
	}

	public boolean answerBelongsToQuestion(int answerId, int questionId) {
	    List<Answer> answers = answerDao.getAnswersByQuestionId(questionId);
	    if (answers == null) return false;
	    for (Answer a : answers) {
	        if (a.getId() == answerId) return true;
	    }
	    return false;
	}

	public boolean isAnswerCorrect(int answerId) {
	    return answerDao.isAnswerCorrect(answerId);
	}

	// New thin wrappers for attempts persistence and details

	// Save a quiz attempt summary and return the generated result (attempt) ID
	public int saveResult(int userId, int score, int total) {
	    return resultsDao.insertResult(userId, score, total);
	}

	// Save one detail row for a question within an attempt
	public void saveResultDetail(int resultId, int questionId, Integer selectedAnswerId, boolean correct) {
	    resultsDao.insertResultDetail(resultId, questionId, selectedAnswerId, correct);
	}

	// List attempts for a user (dashboard)
	public List<ResultAttempt> listResultsByUser(int userId) {
	    return resultsDao.listResultsByUser(userId);
	}

	// List details for a specific attempt (result page)
	public List<ResultDetail> listResultDetails(int resultId) {
	    return resultsDao.listResultDetails(resultId);
	}

	// Convenience getters to support result breakdown pages
	public Question getQuestionById(int id) {
	    return questionDao.getQuestionById(id);
	}

	public Answer getAnswerById(int id) {
	    return answerDao.getAnswerById(id);
	}

}
