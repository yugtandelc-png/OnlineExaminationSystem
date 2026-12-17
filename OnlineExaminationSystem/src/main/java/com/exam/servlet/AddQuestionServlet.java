
package com.exam.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.QuestionDAO;

@WebServlet("/AddQuestionServlet")
public class AddQuestionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp");
            return;
        }

        String question =
            request.getParameter("question");

        String op1 = request.getParameter("option1");
        String op2 = request.getParameter("option2");
        String op3 = request.getParameter("option3");
        String op4 = request.getParameter("option4");

        int answer = Integer.parseInt(
            request.getParameter("answer"));

        QuestionDAO dao = new QuestionDAO();

        boolean status = dao.addQuestion(
            question, op1, op2, op3, op4, answer
        );

        if (status) {
            response.sendRedirect("admin-dashboard.jsp?added=1");
        } else {
            response.sendRedirect("add-question.jsp?error=1");
        }
    }
}

