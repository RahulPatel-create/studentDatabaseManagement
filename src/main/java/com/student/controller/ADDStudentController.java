package com.student.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ADDStudentController")
public class ADDStudentController extends HttpServlet {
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
			  String idString = request.getParameter("roll_no");
		   roll_no = Integer.parseInt(idString);
		   name = request.getParameter("name");
		   class_name = request.getParameter("class_name");
		     addUsers(); 
		      RequestDispatcher dispatcher = request.getRequestDispatcher("/StudentController");
		      dispatcher.forward(request, response);
		  }
		private void addUsers() {   
		       try   
		       		 {
		    	String sql = "INSERT INTO users (id, name, roll_no) VALUES ("+ roll_no + ",'"+ name +"','" + class_name +"');";
		      Statement stmt = conn.createStatement();
		      int rowsAffected =  stmt.executeUpdate(sql);
		      System.out.println("ROWAFFECTED"+rowsAffected);    
		      }
		     catch (SQLException e) {
		      // Handle database errors
		    }   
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
