<html>
<head>
<title>Student Application</title>
<link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>

<h1>Student Application</h1>
<hr>

<div>
    <div style="text-align:center;">
        <h3>Student Database</h3>
        <form action="StudentController" method="get">     
            <input type="submit" value="Click Here to Get Student Details">
        </form>
    </div>
</div>

<div>
    <div style="text-align:center;">
        <h3>Add Student</h3>
        <form action="addStudents.jsp" method="get">     
            <input type="submit" value="Click Here to Add Student Details">
        </form>
    </div>
</div>

<div>
    <div style="text-align:center;">
        <h3>Delete Student</h3>
        <form action="deletestudents.jsp" method="get">     
            <input type="submit" value="Click Here to Delete Student Details">
        </form>
    </div>
</div>

<div>
    <div style="text-align:center;">
        <h3>Update Student</h3>
        <form action="updatestudents.jsp" method="get">     
            <input type="submit" value="Click Here to Update Student Details">
        </form>
    </div>
</div>

</body>
</html>
