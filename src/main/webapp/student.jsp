<%@ page import="java.util.List" %>
<%@ page import="com.student.bean.Students" %>

<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>
    <h1>Student Dashboard</h1>
    <hr>

    <!-- Student Table -->
    <div>
        <table>
            <thead>
                <tr>
                    <th>Roll No</th>
                    <th>Name</th>
                    <th>Class</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Students> students = (List<Students>) request.getAttribute("students");
                    int i = 0;
                    if (students != null) {
                        for (Students student : students) {
                            i++;
                %>
                <tr>
                    <td><%= student.getRollNO() %></td>
                    <td><%= student.getName() %></td>
                    <td><%= student.getClass_name() %></td>
                </tr>
                <%      }
                    }
                %>
            </tbody>
        </table>
    </div>

    <!-- Student Count -->

    <h2 style="text-align:center; margin:20px 0;">Total Students: <%= i %></h2>
    <button 
    onclick="window.location.href='<%= request.getContextPath() %>/StudentController?action=organizeByClass'" 
    style="display:block; margin:20px auto; padding:10px 20px; font-size:16px;">
    Organize by Class
</button>


    <!-- Add Student -->
    <h3>Add Student</h3>
    <div>
        <form action="StudentController" method="post">
            <label for="roll_no_add">Roll No:</label>
            <input type="number" name="roll_no" id="roll_no_add" required>

            <label for="name_add">Name:</label>
            <input type="text" name="name" id="name_add" required>

            <label for="class_name_add">Class:</label>
            <input type="text" name="class_name" id="class_name_add" required>

            <input type="submit" value="Add Student">
        </form>
    </div>

    <!-- Update/Delete Student (shared roll_no input) -->
    <h3>Update / Delete Student</h3>
    <div>
        <form action="StudentController" method="post">
            <label for="roll_no_manage">Roll No:</label>
            <input type="number" name="roll_no" id="roll_no_manage" required>

            <button type="submit" name="_method" value="DELETE">Delete</button>
            <button type="submit" name="_method" value="UPDATE">Update</button>
        </form>
    </div>

    <!-- Back Button -->
    <div style="margin-top: 20px; text-align: center;">
        <button onclick="window.location.href='index.jsp'">Back</button>
    </div>
</body>
</html>
