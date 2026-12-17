
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card mx-auto p-4"
         style="max-width:400px">

        <h2 class="text-center">Admin Login</h2>

        <% if(request.getParameter("error") != null) { %>
            <p class="text-danger">Invalid admin details!</p>
        <% } %>

        <form action="AdminLoginServlet" method="post">

            <input type="text" name="username"
            placeholder="Username"
            class="form-control mb-3" required>

            <input type="password" name="password"
            placeholder="Password"
            class="form-control mb-3" required>

            <button class="btn btn-primary w-100">
                Admin Login
            </button>

        </form>

    </div>
</div>

</body>
</html>
