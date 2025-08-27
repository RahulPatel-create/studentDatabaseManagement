package com.student.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import com.student.bean.Students;
@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	
	// MySQL database connection details
	 private static final String URL = "jdbc:mysql://localhost:3306/studentdatabase";
	  private static final String USERNAME = "root";
	  private static final String PASSWORD = "1234";
	  private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	  
	  Connection conn = null;
	  
	  //initiliaze the DB connection
	  public void init() throws ServletException {
			 try {
		         Class.forName(DRIVER);
		         conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		         conn.setAutoCommit(true);
		     } catch (ClassNotFoundException | SQLException e) {
		         e.printStackTrace();
		     } 
		  }
	  @Override
	  protected void doGet(HttpServletRequest request, HttpServletResponse response)
	  		throws ServletException, IOException{
		  
		  String action = request.getParameter("action");

		    if ("organizeByClass".equals(action)) {
		        // fetch students (use DAO instead of getStudents() if you have one)
		        List<Students> students = getStudents();
		        request.setAttribute("students", students);

		        RequestDispatcher rd = request.getRequestDispatcher("organizedbyclass.jsp");
		        rd.forward(request, response);
		        return; // prevent falling through
		    }
		  
		  List<Students> students = getStudents();
	      request.setAttribute("students", students);
	      RequestDispatcher dispatcher = request.getRequestDispatcher("student.jsp");
	      dispatcher.forward(request, response);
	  }
	  private List<Students> getStudents(){
		  List<Students> students = new ArrayList<>();
		  
		  try {
			  String sql = "SELECT * FROM students";
			  Statement stmt = conn.createStatement();
			  ResultSet rs = stmt.executeQuery(sql);
			  
			  while(rs.next()) {
				  int roll_no = rs.getInt("roll_no");
				  String name = rs.getString("name");
				  String class_name = rs.getString("class_name");
				  Students student = new Students(name, class_name,roll_no);
				  students.add(student);
			  }
			  
			  
		  }catch (Exception e) {
			  e.printStackTrace();
		  }
		  return students;
	  }
	  @Override
	  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
		  
		  String method = request.getParameter("_method");
		  String name = request.getParameter("name");
	        String rollnoStr = request.getParameter("roll_no");
	        String class_name = request.getParameter("class_name");
	        
	        if("DELETE".equalsIgnoreCase(method)) {
	        	doDelete(request,response);
	        
	        	return;
	        }else if("UPDATE".equalsIgnoreCase(method)) {
	        	doPut(request,response);
	        	
	        	return;
	        }
	        
	        try {
	            if (name != null && rollnoStr != null && class_name != null) {
	                int roll_no = Integer.parseInt(rollnoStr);
	               

//	                

	                String sql = "INSERT INTO students (roll_no, name, class_name) VALUES (?, ?, ?)";
	                PreparedStatement pstmt = conn.prepareStatement(sql);
	                pstmt.setInt(1, roll_no);
	                pstmt.setString(2, name);
	                pstmt.setString(3, class_name);
	                pstmt.executeUpdate();

	                pstmt.close();
	                
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // After inserting, call doGet() to refresh table + form
	        response.sendRedirect(request.getContextPath() + "/StudentController");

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
	  protected void doPut(HttpServletRequest request, HttpServletResponse response)
		   		throws ServletException, IOException{
		  String rollNo = request.getParameter("roll_no");
		  request.setAttribute("roll_no", rollNo);
          RequestDispatcher rd = request.getRequestDispatcher("updatestudents.jsp");
          rd.forward(request, response);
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
