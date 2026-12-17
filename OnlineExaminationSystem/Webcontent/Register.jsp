
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card mx-auto p-4"
         style="max-width:450px">

        <h2 class="text-center">Student Registration</h2>

        <% if(request.getParameter("error") != null) { %>
            <p class="text-danger">
                Registration failed. Check your details.
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/RegisterServlet" method="post">

            <label>Name</label>
            <input type="text" name="name"
            class="form-control mb-3" required>

            <label>Email</label>
            <input type="email" name="email"
            class="form-control mb-3" required>

            <label>Password</label>
            <input type="password" name="password"
            class="form-control mb-3" required>

            <button class="btn btn-success w-100">
                Register
            </button>

        </form>

        <p class="mt-3">
            Already registered?
            <a href="Login.jsp">Login</a>
        </p>

    </div>
</div>

</body>
</html>
