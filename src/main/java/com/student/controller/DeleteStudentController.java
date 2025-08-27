package com.student.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteStudentController")
public class DeleteStudentController extends HttpServlet{
		
	// MySQL database connection details
	  private static final String URL = "jdbc:mysql://localhost:3306/studentdatabase";
	  private static final String USERNAME = "root";
	  private static final String PASSWORD = "1234";
	  private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	  Connection conn = null;
	  int roll_no= 0;
	  String name = null;
	  String class_name = null;
	public void init() throws ServletException {
		 try {
	         Class.forName(DRIVER);
	         conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
	     } catch (ClassNotFoundException | SQLException e) {
	         e.printStackTrace();
	     } 	  
	  }
	 @Override
	  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
		  
		  String method = request.getParameter("_method");
		  
		  if("DELETE".equalsIgnoreCase(method)) {
			  doDelete(request,response);
			  return;
		  }
		  
	 }	  
	 @Override
	  protected void doDelete(HttpServletRequest request, HttpServletResponse response)
	   		throws ServletException, IOException{
		  String rollnoStr = request.getParameter("roll_no");
		  try {
		  if(rollnoStr != null) {
			  int roll_no =Integer.parseInt(rollnoStr);
			  
			  String sql = "DELETE FROM students WHERE roll_no = ?";
			  PreparedStatement pstmt = conn.prepareStatement(sql);
			  pstmt.setInt(1, roll_no);
			  pstmt.executeUpdate();
			  
			  pstmt.close();
			  
		  }}catch (Exception e) {
			  e.printStackTrace();
		  }
		  response.sendRedirect(request.getContextPath() + "/StudentController");
	  }
	 @Override
	  public void destroy() {
	      try {
	          if (conn != null && !conn.isClosed()) {
	              conn.close();
	          }
	      } catch (SQLException e) {
	          e.printStackTrace();
	      }
	  }
}
