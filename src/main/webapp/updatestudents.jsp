<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Update Student</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>
    <h1>Update Student</h1>
    <hr>

    <div>
        <form action="UpdateStudentController" method="post">
            <!-- Old roll no (hidden) -->
             <%
            String rollNo = (String) request.getAttribute("roll_no");
            if (rollNo == null) {
        %>
            <!-- If redirected from index.jsp: show input for old roll no -->
            <label for="old_roll_no">Old Roll No:</label>
            <input type="number" name="old_roll_no" id="old_roll_no" required>
            <br><br>
        <%
            } else {
        %>
            <!-- If redirected from StudentController: keep old roll no hidden -->
            <input type="hidden" name="old_roll_no" value="<%= rollNo %>">
        <%
            }
        %>

            <label for="new_roll_no">New Roll No:</label>
            <input type="number" id="new_roll_no" name="new_roll_no" required>

            <label for="name">New Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="class">New Class:</label>
            <input type="text" id="class" name="class" required>

            <button type="submit">Update</button>
        </form>
    </div>
    <!-- Back Button -->
    <div style="margin-top: 20px; text-align: center;">
        <button onclick="window.location.href='index.jsp'">Back</button>
    </div>
</body>
</html>
