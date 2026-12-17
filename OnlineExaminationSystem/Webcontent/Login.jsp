
<!DOCTYPE html>
<html>
<head>
    <title>Student Login</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card mx-auto p-4"
         style="max-width:400px">

        <h2 class="text-center">Student Login</h2>

        <% if(request.getParameter("error") != null) { %>
            <p class="text-danger">Invalid email or password!</p>
        <% } %>

        <% if(request.getParameter("success") != null) { %>
            <p class="text-success">Registration successful!</p>
        <% } %>

        <form action="LoginServlet" method="post">

            <input type="email" name="email"
            placeholder="Email"
            class="form-control mb-3" required>

            <input type="password" name="password"
            placeholder="Password"
            class="form-control mb-3" required>

            <button class="btn btn-primary w-100">
                Login
            </button>

        </form>

        <a href="Register.jsp" class="mt-3">
            Create Account
        </a>

    </div>

</div>

</body>
</html>
