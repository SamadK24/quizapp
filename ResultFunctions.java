package com.quizapp.dbConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.quizapp.model.ResultAttempt;
import com.quizapp.model.ResultDetail;

public class ResultFunctions {
	public int insertResult(int userId, int score, int total) {
	    String sql = "INSERT INTO results (user_id, score, total) VALUES (?, ?, ?)";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setInt(1, userId);
	        ps.setInt(2, score);
	        ps.setInt(3, total);
	        ps.executeUpdate();
	        try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()) return rs.getInt(1);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return -1;
	}

	public void insertResultDetail(int resultId, int questionId, Integer selectedAnswerId, boolean correct) {
	    String sql = "INSERT INTO result_details (result_id, question_id, selected_answer_id, is_correct) VALUES (?, ?, ?, ?)";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, resultId);
	        ps.setInt(2, questionId);
	        if (selectedAnswerId == null) ps.setNull(3, Types.INTEGER);
	        else ps.setInt(3, selectedAnswerId);
	        ps.setInt(4, correct ? 1 : 0);
	        ps.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	public List<ResultAttempt> listResultsByUser(int userId) {
	    String sql = "SELECT id, score, total, created_at FROM results WHERE user_id = ? ORDER BY created_at DESC";
	    List<ResultAttempt> list = new ArrayList<>();
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, userId);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                ResultAttempt r = new ResultAttempt();
	                r.setId(rs.getInt("id"));
	                r.setUserId(userId);
	                r.setScore(rs.getInt("score"));
	                r.setTotal(rs.getInt("total"));
	                r.setCreatedAt(rs.getTimestamp("created_at"));
	                list.add(r);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	public List<ResultDetail> listResultDetails(int resultId) {
	    String sql = "SELECT question_id, selected_answer_id, is_correct FROM result_details WHERE result_id = ? ORDER BY id ASC";
	    List<ResultDetail> list = new ArrayList<>();
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, resultId);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                ResultDetail d = new ResultDetail();
	                d.setResultId(resultId);
	                d.setQuestionId(rs.getInt("question_id"));
	                int sel = rs.getInt("selected_answer_id");
	                d.setSelectedAnswerId(rs.wasNull() ? null : sel);
	                d.setCorrect(rs.getInt("is_correct") == 1);
	                list.add(d);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return list;
	}

}
