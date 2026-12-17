
package com.exam.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.StudentDAO;
import com.exam.model.Student;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        Student s = new Student();

        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setPassword(request.getParameter("password"));

        StudentDAO dao = new StudentDAO();

        if (dao.register(s)) {

            response.sendRedirect("Login.jsp?success=1");

        } else {

            response.sendRedirect("Register.jsp?error=1");
        }
    }
}
