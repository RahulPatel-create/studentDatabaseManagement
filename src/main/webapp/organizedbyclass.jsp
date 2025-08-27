<%@ page import="java.util.*" %>
<%@ page import="com.student.bean.Students" %>

<html>
<head>
<title>Organized Class
</title>
<link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/student.css">
</head>
<body>
		
		 <h2 style="text-align:center; margin-top:40px;">Students Organized by Class</h2>
    <%
   		 List<Students> students = (List<Students>) request.getAttribute("students");
        if (students != null) {
            // Group students by class
            Map<String, List<Students>> classMap = new HashMap<>();
            for (Students s : students) {
                classMap.computeIfAbsent(s.getClass_name(), k -> new ArrayList<>()).add(s);
            }

            // Iterate over each class
            for (Map.Entry<String, List<Students>> entry : classMap.entrySet()) {
    %>
        <h3 style="text-align:center;">Class: <%= entry.getKey() %></h3>
        <table border="1" style="margin:auto; text-align:center; margin-bottom:20px;">
            <thead>
                <tr>
                    <th>Roll No</th>
                    <th>Name</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Students s : entry.getValue()) {
                %>
                <tr>
                    <td><%= s.getRollNO() %></td>
                    <td><%= s.getName() %></td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    <%
            }
        }
    %>
		 <!-- Back Button -->
    <div style="margin-top: 20px; text-align: center;">
        <button onclick="window.location.href='index.jsp'">Back</button>
    </div>
</body>
</html>