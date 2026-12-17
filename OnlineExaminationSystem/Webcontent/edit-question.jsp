
<%@ page import="com.exam.dao.QuestionDAO" %>
<%@ page import="com.exam.model.Question" %>

<%
if(session.getAttribute("admin") == null) {
    response.sendRedirect("admin-login.jsp");
    return;
}

int id = Integer.parseInt(request.getParameter("id"));

QuestionDAO dao = new QuestionDAO();
Question q = dao.getQuestion(id);

if(q == null) {
    response.sendRedirect("admin-dashboard.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Question</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body>

<div class="container mt-5">

    <div class="card p-4">

        <h2>Update Question</h2>

        <form action="UpdateQuestionServlet" method="post">

            <input type="hidden" name="id"
            value="<%= q.getId() %>">

            <label>Question</label>
            <textarea name="question"
            class="form-control mb-3" required><%= q.getQuestion() %></textarea>

            <label>Option 1</label>
            <input name="option1" class="form-control mb-3"
            value="<%= q.getOption1() %>" required>

            <label>Option 2</label>
            <input name="option2" class="form-control mb-3"
            value="<%= q.getOption2() %>" required>

            <label>Option 3</label>
            <input name="option3" class="form-control mb-3"
            value="<%= q.getOption3() %>" required>

            <label>Option 4</label>
            <input name="option4" class="form-control mb-3"
            value="<%= q.getOption4() %>" required>

            <label>Correct Answer (1-4)</label>
            <input type="number" name="answer"
            min="1" max="4"
            class="form-control mb-3" required>

            <button class="btn btn-primary">
                Update Question
            </button>

        </form>

    </div>

</div>

</body>
</html>
