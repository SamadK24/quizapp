package com.quizapp.dbConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.quizapp.model.Answer;

public class AFunctions {
	public List<Answer> getAnswersByQuestionId(int questionId) {
	    String sql = "SELECT id, question_id, answer_text, is_correct FROM answers WHERE question_id = ? ORDER BY id";
	    List<Answer> list = new ArrayList<>();

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, questionId);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Answer a = new Answer();
	                a.setId(rs.getInt("id"));
	                a.setQuestionId(rs.getInt("question_id"));
	                a.setAnswerText(rs.getString("answer_text"));
	                a.setCorrect(rs.getInt("is_correct") == 1);
	                list.add(a);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	public boolean isAnswerCorrect(int answerId) {
	    String sql = "SELECT is_correct FROM answers WHERE id = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, answerId);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt("is_correct") == 1;
	            }
	            return false;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public Answer getAnswerById(int answerId) {
	    String sql = "SELECT id, question_id, answer_text, is_correct FROM answers WHERE id = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, answerId);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                Answer a = new Answer();
	                a.setId(rs.getInt("id"));
	                a.setQuestionId(rs.getInt("question_id"));
	                a.setAnswerText(rs.getString("answer_text"));
	                a.setCorrect(rs.getInt("is_correct") == 1);
	                return a;
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}


}

