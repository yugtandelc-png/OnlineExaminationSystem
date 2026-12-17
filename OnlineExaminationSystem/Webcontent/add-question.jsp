
<!DOCTYPE html>
<html>
<head>
    <title>Add Question</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card p-4 mx-auto"
         style="max-width:600px">

        <h2>Add Examination Question</h2>

        <% if(request.getParameter("error") != null) { %>
            <p class="text-danger">Unable to add question.</p>
        <% } %>

        <form action="AddQuestionServlet" method="post">

            <label>Question</label>
            <textarea name="question"
            class="form-control mb-3" required></textarea>

            <label>Option 1</label>
            <input name="option1"
            class="form-control mb-3" required>

            <label>Option 2</label>
            <input name="option2"
            class="form-control mb-3" required>

            <label>Option 3</label>
            <input name="option3"
            class="form-control mb-3" required>

            <label>Option 4</label>
            <input name="option4"
            class="form-control mb-3" required>

            <label>Correct Answer</label>

            <select name="answer"
            class="form-control mb-3" required>

                <option value="1">Option 1</option>
                <option value="2">Option 2</option>
                <option value="3">Option 3</option>
                <option value="4">Option 4</option>

            </select>

            <button class="btn btn-success w-100">
                Add Question
            </button>

        </form>

    </div>
</div>

</body>
</html>
