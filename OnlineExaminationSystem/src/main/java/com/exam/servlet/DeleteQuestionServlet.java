
package com.exam.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.QuestionDAO;

@WebServlet("/DeleteQuestionServlet")
public class DeleteQuestionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp");
            return;
        }

        int id = Integer.parseInt(
            request.getParameter("id"));

        QuestionDAO dao = new QuestionDAO();

        dao.deleteQuestion(id);

        response.sendRedirect("admin-dashboard.jsp");
    }
}
