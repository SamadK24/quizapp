package com.quizapp.model;

public class ResultDetail {
	private int resultId;
	private int questionId;
	private Integer selectedAnswerId;
	private boolean correct;

	public int getResultId() {
		return resultId;
	}

	public void setResultId(int resultId) {
		this.resultId = resultId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public Integer getSelectedAnswerId() {
		return selectedAnswerId;
	}

	public void setSelectedAnswerId(Integer selectedAnswerId) {
		this.selectedAnswerId = selectedAnswerId;
	}

	public boolean isCorrect() {
		return correct;
	}

	public void setCorrect(boolean correct) {
		this.correct = correct;
	}

}
