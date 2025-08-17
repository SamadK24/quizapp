package com.quizapp.dbConn;

import java.sql.Connection;

public class TestDB {

	
	public static void main(String[] args) {
		try (Connection conn=DBConnection.getConnection()){
			if(conn!=null) {
				System.out.println("Connected successfully");
			}
			else {
				System.out.println("Connection failed");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
