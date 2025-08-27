<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Delete Student</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>
    <h1>Delete Student</h1>
    <hr>

    <div>
        <form action="DeleteStudentController" method="post">
            <!-- method override -->
            <input type="hidden" name="_method" value="DELETE">

            <label for="roll_no">Roll Number:</label>
            <input type="number" name="roll_no" id="roll_no" required>

            <input type="submit" value="Delete Student">
        </form>
    </div>

    <div style="margin-top: 20px; text-align: center;">
        <button onclick="window.location.href='index.jsp'">Back</button>
    </div>
</body>
</html>
