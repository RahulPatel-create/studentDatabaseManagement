package com.student.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStudentController")
public class UpdateStudentController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String oldRollNo = request.getParameter("old_roll_no");
        String newRollNo = request.getParameter("new_roll_no");
        String name = request.getParameter("name");
        String className = request.getParameter("class");

        try {
            StudentController conn = new StudentController();
            conn.init();

            PreparedStatement ps = conn.conn.prepareStatement(
                "UPDATE students SET roll_no=?, name=?, class_name=? WHERE roll_no=?"
            );
            ps.setInt(1, Integer.parseInt(newRollNo));
            ps.setString(2, name);
            ps.setString(3, className);
            ps.setInt(4, Integer.parseInt(oldRollNo));

            int rows = ps.executeUpdate();
            response.getWriter().println(rows + " Student updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect(request.getContextPath() + "/StudentController");
    }
}
