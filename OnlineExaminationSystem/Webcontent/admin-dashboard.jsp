
<%@ page import="java.util.*" %>
<%@ page import="com.exam.dao.QuestionDAO" %>
<%@ page import="com.exam.model.Question" %>

<%
if(session.getAttribute("admin") == null) {
    response.sendRedirect("admin-login.jsp");
    return;
}

QuestionDAO dao = new QuestionDAO();
List<Question> questions = dao.getAllQuestions();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h2>Admin Dashboard</h2>

    <a href="add-question.jsp"
       class="btn btn-success mb-3">
       Add Question
    </a>

    <a href="AdminLogoutServlet"
       class="btn btn-danger mb-3">
       Logout
    </a>

    <% if(request.getParameter("added") != null) { %>
        <p class="text-success">Question added successfully!</p>
    <% } %>

    <h4>Manage Questions</h4>

    <table class="table table-bordered table-striped">

        <tr>
            <th>ID</th>
            <th>Question</th>
            <th>Action</th>
        </tr>

        <% for(Question q : questions) { %>

        <tr>
            <td><%= q.getId() %></td>

            <td><%= q.getQuestion() %></td>

            <td>
                <a href="DeleteQuestionServlet?id=<%= q.getId() %>"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Delete this question?')">
                   Delete
                </a>
                
                <a href="edit-question.jsp?id=<%= q.getId() %>"
   class="btn btn-warning btn-sm">
   Edit
</a>
            </td>
        </tr>

        <% } %>

    </table>

</div>

</body>
</html>

