
<!DOCTYPE html>
<html>
<head>
    <title>Exam Result</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card p-5 text-center">

        <h1 class="text-success">
            Examination Result
        </h1>

        <hr>

        <h4>Total Questions: ${total}</h4>

        <h4>Correct Answers: ${correct}</h4>

        <h4>Marks Obtained: ${marks}</h4>

        <h4>
            Percentage:
            <%
                int total = (Integer) request.getAttribute("total");
                int marks = (Integer) request.getAttribute("marks");

                double percentage = total == 0
                    ? 0 : marks * 100.0 / total;
            %>

            <%= String.format("%.2f", percentage) %>%
        </h4>

        <a href="index.jsp"
        class="btn btn-primary mt-3">
            Back to Home
        </a>

    </div>

</div>

</body>
</html>
