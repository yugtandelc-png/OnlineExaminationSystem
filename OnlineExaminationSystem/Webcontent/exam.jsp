
<%@ page import="java.util.*" %>
<%@ page import="com.exam.model.Question" %>

<%
@SuppressWarnings("unchecked")
List<Question> questions =
    (List<Question>) request.getAttribute("questions");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Online Examination</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h2 class="text-center">Online Examination</h2>

    <form action="SubmitExamServlet" method="post">

        <% if(questions != null) {
            int i = 1;

            for(Question q : questions) { %>

            <div class="card p-3 mb-3">

                <h5>
                    <%= i++ %>. <%= q.getQuestion() %>
                </h5>

                <input type="hidden"
                name="qid"
                value="<%= q.getId() %>">

                <div>
                    <input type="radio"
                    name="answer_<%= q.getId() %>"
                    value="1">
                    <%= q.getOption1() %>
                </div>

                <div>
                    <input type="radio"
                    name="answer_<%= q.getId() %>"
                    value="2">
                    <%= q.getOption2() %>
                </div>

                <div>
                    <input type="radio"
                    name="answer_<%= q.getId() %>"
                    value="3">
                    <%= q.getOption3() %>
                </div>

                <div>
                    <input type="radio"
                    name="answer_<%= q.getId() %>"
                    value="4">
                    <%= q.getOption4() %>
                </div>

            </div>

        <% }
        } %>

        <button type="submit"
        class="btn btn-success btn-lg">
            Submit Exam
        </button>

    </form>

</div>

</body>
</html>
