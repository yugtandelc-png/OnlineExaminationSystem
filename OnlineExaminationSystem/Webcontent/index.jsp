
<%@ page import="com.exam.model.Student" %>
<%
Student student =
    (Student) session.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Online Examination System</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-primary p-3">
    <span class="navbar-brand">
        Online Examination System
    </span>
</nav>

<div class="container text-center mt-5">

    <h1>Welcome to Online Examination System</h1>

    <p class="lead">
        Attend online MCQ examinations and view results.
    </p>

    <% if(student == null) { %>

        <a href="Register.jsp"
        class="btn btn-success">Register</a>

        <a href="Login.jsp"
        class="btn btn-primary">Student Login</a>

    <% } else { %>

        <h3>Welcome, <%= student.getName() %></h3>

        <a href="ExamServlet"
        class="btn btn-success">Start Exam</a>

        <a href="LogoutServlet"
        class="btn btn-danger">Logout</a>

    <% } %>

    <hr>

    <a href="admin-login.jsp">
        Admin Login
    </a>

</div>

</body>
</html>
