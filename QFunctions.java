package com.quizapp.dbConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.quizapp.model.Question;

public class QFunctions {
	public List<Integer> getAllQuestionIds() {
	    String sql = "SELECT id FROM questions ORDER BY id";
	    List<Integer> ids = new ArrayList<>();

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            ids.add(rs.getInt("id"));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ids;
	}

	public Question getQuestionById(int questionId) {
	    String sql = "SELECT id, question_text FROM questions WHERE id = ?";
	    Question q = null;

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, questionId);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                q = new Question();
	                q.setId(rs.getInt("id"));
	                q.setQuestionText(rs.getString("question_text"));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return q;
	}

}
