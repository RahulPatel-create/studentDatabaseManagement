<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Add Student</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>
    <h1>Add Student</h1>
    <hr>

    <div>
        <form action="ADDStudentController" method="post">
            <label for="roll_no">Roll Number:</label>
            <input type="number" name="roll_no" id="roll_no" required>

            <label for="name">Name:</label>
            <input type="text" name="name" id="name" required>

            <label for="class_name">Class:</label>
            <input type="text" name="class_name" id="class_name" required>

            <input type="submit" value="Add Student">
        </form>
    </div>
    <!-- Back Button -->
    <div style="margin-top: 20px; text-align: center;">
        <button onclick="window.location.href='index.jsp'">Back</button>
    </div>
</body>
</html>
